import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class OrderProcessor {

    private final ExecutorService executor;

    private final PaymentService paymentService = new PaymentService();
    private final InventoryService inventoryService = new InventoryService();
    private final EmailService emailService = new EmailService();

    public OrderProcessor(int threadCount) {
        executor = Executors.newFixedThreadPool(threadCount);
    }

    public List<OrderResult> processAll(List<Order> orders)
            throws InterruptedException {

        List<Callable<OrderResult>> tasks = new ArrayList<>();

        for (Order order : orders) {
            tasks.add(() -> processOrder(order));
        }

        List<Future<OrderResult>> futures = executor.invokeAll(tasks);

        List<OrderResult> results = new ArrayList<>();

        for (Future<OrderResult> future : futures) {
            try {
                results.add(future.get());
            } catch (ExecutionException e) {
                results.add(new OrderResult(
                        "unknown",
                        false,
                        e.getCause().getMessage()
                ));
            }
        }

        return results;
    }

    private OrderResult processOrder(Order order) {
        try {
            if (!paymentService.charge(order)) {
                return new OrderResult(order.id(), false, "Payment declined");
            }

            if (!inventoryService.reserve(order)) {
                return new OrderResult(
                        order.id(),
                        false,
                        "Inventory reservation failed"
                );
            }

            emailService.sendConfirmation(order);

            return new OrderResult(
                    order.id(),
                    true,
                    "Order processed successfully"
            );

        } catch (Exception e) {
            return new OrderResult(order.id(), false, e.getMessage());
        }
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