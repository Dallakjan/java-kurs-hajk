import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Product mouse = new Product("MYSZ-001", "Mysz", "ELEKTRONIKA", new BigDecimal("100"), 8, 4.5);

        Product cable = new Product("KABL-002", "Kabel", "ELEKTRONIKA", new BigDecimal("25"), 0, 4.7);

        Product desk = new Product("BIUR-003", "Biurko", "MEBLE", new BigDecimal("800"), 4, 4.6);

        Product chair = new Product("FOTL-004", "Fotel", "MEBLE", new BigDecimal("600"), 3, 4.4);

        List<Product> products = List.of(mouse, cable, desk, chair);

        Order first = new Order("1", "Jan", LocalDate.of(2026, 1, 10), List.of(new OrderLine(mouse, 2), new OrderLine(cable, 5)));

        Order second = new Order("2", "Anna", LocalDate.of(2026, 1, 11), List.of(new OrderLine(desk, 1), new OrderLine(chair, 2)));

        Order third = new Order("3", "Jan", LocalDate.of(2026, 1, 12), List.of(new OrderLine(mouse, 1)));

        List<Order> orders = List.of(first, second, third);

        SalesReports reports = new SalesReports(products, orders);

        // CZĘŚĆ 1

        System.out.println("=== KATALOG PRODUKTÓW ===");

        System.out.println(reports.availableSorted());
        System.out.println(reports.namesInCategory("ELEKTRONIKA"));
        System.out.println(reports.mostExpensive());
        System.out.println(reports.bestRatedInCategory("MEBLE"));
        System.out.println(reports.page(1, 2));
        System.out.println(reports.allRated());
        System.out.println(reports.hasOutOfStock());
        System.out.println(reports.categoryList());

        // CZĘŚĆ 2

        System.out.println("\n=== GRUPOWANIE ===");

        System.out.println(reports.byCategory());
        System.out.println(reports.countByCategory());
        System.out.println(reports.averageRatingByCategory());
        System.out.println(reports.productNamesByCategory());
        System.out.println(reports.mostExpensiveByCategory());
        System.out.println(reports.splitByAvailability());
        System.out.println(reports.stockValueByCategory());

        // CZĘŚĆ 3

        System.out.println("\n=== ZAMÓWIENIA ===");

        System.out.println(reports.allOrderedProducts());
        System.out.println(reports.orderTotal(first));
        System.out.println(reports.revenueByCustomer());
        System.out.println(reports.unitsSoldByProduct());

        System.out.println("TOP 3:");

        reports.top3BestSelling().forEach(p -> System.out.println(p.name()));

        System.out.println(reports.largestOrder());

        // CZĘŚĆ 4

        System.out.println("\n=== STATYSTYKI ===");

        System.out.println(reports.stockStatistics());
        System.out.println(reports.priceStatsByCategory());

        System.out.println("\n=== RAPORT SPRZEDAŻY ===");

        System.out.println(reports.textReport());
    }
}