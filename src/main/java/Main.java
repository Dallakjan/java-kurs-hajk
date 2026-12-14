import java.math.BigDecimal;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Catalog catalog = new Catalog();

        catalog.add(new Product(
                "E1", "Mysz", new BigDecimal("80"), "Elektronika"
        ));

        catalog.add(new Product(
                "E2", "Klawiatura", new BigDecimal("120"), "Elektronika"
        ));

        catalog.add(new Product(
                "E3", "Monitor", new BigDecimal("700"), "Elektronika"
        ));

        catalog.add(new Product(
                "F1", "Chleb", new BigDecimal("5.50"), "Żywność"
        ));

        catalog.add(new Product(
                "F2", "Mleko", new BigDecimal("4"), "Żywność"
        ));

        catalog.add(new Product(
                "F3", "Ser", new BigDecimal("12"), "Żywność"
        ));

        catalog.add(new Product(
                "B1", "Zeszyt", new BigDecimal("6"), "Biuro"
        ));

        catalog.add(new Product(
                "B2", "Długopis", new BigDecimal("3"), "Biuro"
        ));

        PriceList prices = new PriceList();

        prices.addThreshold(2, new BigDecimal("5"));
        prices.addThreshold(3, new BigDecimal("10"));
        prices.addThreshold(5, new BigDecimal("15"));

        OrderQueue queue = new OrderQueue();

        OrderService service = new OrderService(catalog, prices, queue);

        List<Order> orders = List.of(
                new Order("Z1", "Anna", 2, List.of("E1", "E2")),
                new Order("Z2", "Jan", 5, List.of("E3")),
                new Order("Z3", "Ola", 3, List.of("F1", "F2", "F2")),
                new Order("Z4", "Piotr", 4,
                        List.of("B1", "B2", "F1", "F2", "F3")),
                new Order("Z5", "Anna", 1, List.of("B2", "X1"))
        );

        System.out.println("Liczba produktów: " + catalog.size());

        for (String cat : catalog.getCategories()) {
            System.out.println(cat + ": " + catalog.findByCategory(cat));
        }

        System.out.println("Według nazwy: " + catalog.sortedByName());

        System.out.println("Od najdroższego: "
                + catalog.sortedByPriceDesc());

        System.out.println("Progi do 5 szt.: "
                + prices.thresholdsUpTo(5));

        System.out.println("Rabat dla 4 szt.: "
                + prices.getDiscountFor(4) + "%");

        System.out.println("Próg po 3 szt.: "
                + prices.nextThresholdAfter(3).orElseThrow());

        for (Order o : orders) {
            queue.submit(o);

            List<String> missing = service.findUnavailableSkus(o);

            System.out.println(o.id() + " | " + (missing.isEmpty()
                    ? service.calculateTotal(o) + " zł"
                    : "Brakujące SKU: " + missing));
        }

        for (int i = 0; i < 3; i++) {
            System.out.println("Zrealizowano: "
                    + queue.processNext().orElseThrow().id());
        }

        System.out.println("Cofnięto: "
                + queue.undoLast().orElseThrow().id());

        System.out.println("Następne: "
                + queue.peekNext().orElseThrow().id());

        System.out.println("Historia: " + queue.getHistory());

        System.out.println("Statusy: " + queue.groupByStatus());

        System.out.println("Klienci: "
                + queue.findCustomersWithPendingOrders());

        System.out.println("SKU w kolejce: "
                + service.countProductsInPendingOrders());
    }
}