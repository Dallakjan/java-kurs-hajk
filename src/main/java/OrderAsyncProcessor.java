import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class OrderAsyncProcessor {

    private final ExecutorService executor;

    private final PaymentService paymentService = new PaymentService();
    private final InventoryService inventoryService = new InventoryService();
    private final EmailService emailService = new EmailService();

    public OrderAsyncProcessor(int threadCount) {
        executor = Executors.newFixedThreadPool(threadCount);
    }

    public CompletableFuture<OrderResult> processAsync(Order order) {

        return CompletableFuture
                .supplyAsync(() -> paymentService.charge(order), executor)

                .thenCompose(paymentSuccessful -> {
                    if (!paymentSuccessful) {
                        return CompletableFuture.failedFuture(
                                new RuntimeException("Payment declined")
                        );
                    }

                    return CompletableFuture.supplyAsync(
                            () -> inventoryService.reserve(order),
                            executor
                    );
                })

                .thenCompose(inventoryReserved -> {
                    if (!inventoryReserved) {
                        return CompletableFuture.failedFuture(
                                new RuntimeException(
                                        "Inventory reservation failed"
                                )
                        );
                    }

                    return CompletableFuture.runAsync(
                            () -> emailService.sendConfirmation(order),
                            executor
                    );
                })

                .thenApply(result -> new OrderResult(
                        order.id(),
                        true,
                        "Order processed successfully"
                ))

                .exceptionally(exception -> new OrderResult(
                        order.id(),
                        false,
                        exception.getCause() != null
                                ? exception.getCause().getMessage()
                                : exception.getMessage()
                ));
    }

    public CompletableFuture<String> buildSummary(Order order) {

        CompletableFuture<String> customerData =
                CompletableFuture.supplyAsync(
                        () -> "Customer: " + order.customer(),
                        executor
                );

        CompletableFuture<String> orderHistory =
                CompletableFuture.supplyAsync(
                        () -> "Order: " + order.id(),
                        executor
                );

        CompletableFuture<String> inventoryStatus =
                CompletableFuture.supplyAsync(
                        () -> "Inventory status: available",
                        executor
                );

        return customerData
                .thenCombine(orderHistory, (customer, history) ->
                        customer + "\n" + history
                )
                .thenCombine(inventoryStatus, (summary, inventory) ->
                        summary + "\n" + inventory
                );
    }

    public List<OrderResult> processAllAsync(List<Order> orders) {

        List<CompletableFuture<OrderResult>> futures = new ArrayList<>();

        for (Order order : orders) {
            futures.add(processAsync(order));
        }

        CompletableFuture.allOf(
                futures.toArray(new CompletableFuture[0])
        ).join();

        List<OrderResult> results = new ArrayList<>();

        for (CompletableFuture<OrderResult> future : futures) {
            results.add(future.join());
        }

        return results;
    }

    public void shutdown() {
        executor.shutdown();

        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}