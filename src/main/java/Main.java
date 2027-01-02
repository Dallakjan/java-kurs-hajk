import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    public static void main(String[] args) throws Exception {

        testBookingSystem();
        testAdjacentReservations();
        testOrderProcessor();
        testAsyncProcessor();
    }

    private static void testBookingSystem() throws Exception {

        System.out.println("=== BOOKING SYSTEM ===");

        for (int run = 1; run <= 10; run++) {

            BookingSystem bookingSystem = new BookingSystem();
            ExecutorService executor = Executors.newFixedThreadPool(10);

            CountDownLatch start = new CountDownLatch(1);
            AtomicInteger successful = new AtomicInteger();

            for (int i = 1; i <= 10; i++) {

                int customer = i;

                executor.submit(() -> {
                    try {
                        start.await();

                        for (int seat = 1; seat <= 5; seat++) {
                            if (bookingSystem.reserve(
                                    seat,
                                    "Customer " + customer
                            )) {
                                successful.incrementAndGet();
                            }
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }

            start.countDown();
            executor.shutdown();

            while (!executor.isTerminated()) {
                Thread.sleep(10);
            }

            System.out.println("Run: " + run);
            System.out.println("Successful: " + successful.get());
            System.out.println(bookingSystem.reservations());

            if (successful.get() != 5) {
                throw new AssertionError("Booking test failed");
            }
        }
    }

    private static void testAdjacentReservations() throws Exception {

        System.out.println("\n=== ADJACENT RESERVATIONS ===");

        BookingSystem bookingSystem = new BookingSystem();

        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch start = new CountDownLatch(1);

        Future<Boolean> first = executor.submit(() -> {
            start.await();
            return bookingSystem.reserveAdjacent(1, 3, "Customer A");
        });

        Future<Boolean> second = executor.submit(() -> {
            start.await();
            return bookingSystem.reserveAdjacent(3, 3, "Customer B");
        });

        start.countDown();

        System.out.println("First: " + first.get());
        System.out.println("Second: " + second.get());

        System.out.println(bookingSystem.reservations());

        executor.shutdown();
    }

    private static void testOrderProcessor() throws Exception {

        System.out.println("\n=== ORDER PROCESSOR ===");

        OrderProcessor processor = new OrderProcessor(4);

        try {
            List<OrderResult> results =
                    processor.processAll(createOrders());

            results.forEach(System.out::println);
        } finally {
            processor.shutdown();
        }
    }

    private static void testAsyncProcessor() {

        System.out.println("\n=== ASYNC PROCESSOR ===");

        OrderAsyncProcessor processor = new OrderAsyncProcessor(4);

        try {
            List<Order> orders = createOrders();

            System.out.println(
                    processor.processAsync(orders.get(0)).join()
            );

            System.out.println(
                    processor.buildSummary(orders.get(0)).join()
            );

            List<OrderResult> results =
                    processor.processAllAsync(orders);

            results.forEach(System.out::println);

        } finally {
            processor.shutdown();
        }
    }

    private static List<Order> createOrders() {

        List<Order> orders = new ArrayList<>();

        orders.add(new Order("1", "Alice", new BigDecimal("100")));
        orders.add(new Order("2", "Bob", new BigDecimal("200")));
        orders.add(new Order("3", "Charlie", new BigDecimal("300")));
        orders.add(new Order("4", "David", new BigDecimal("400")));

        return orders;
    }
}