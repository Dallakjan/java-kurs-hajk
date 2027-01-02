//import java.math.BigDecimal;
//import java.util.*;
//
//import static java.util.Comparator.*;
//import static java.util.stream.Collectors.*;
//
//public class SalesReports {
//
//    private final List<Product> products;
//    private final List<Order> orders;
//
//    public SalesReports(List<Product> products, List<Order> orders) {
//        this.products = List.copyOf(products);
//        this.orders = List.copyOf(orders);
//    }
//
//    // 1. Dostępne produkty posortowane po cenie
//    public List<Product> availableSorted() {
//        return products.stream()
//                .filter(p -> p.stock() > 0)
//                .sorted(comparing(Product::price))
//                .toList();
//    }
//
//    // 2. Nazwy produktów z kategorii alfabetycznie
//    public List<String> namesInCategory(String category) {
//        return products.stream()
//                .filter(p -> p.category().equals(category))
//                .map(Product::name)
//                .sorted()
//                .toList();
//    }
//
//    // 3. Najdroższy produkt
//    public Optional<Product> mostExpensive() {
//        return products.stream()
//                .max(comparing(Product::price));
//    }
//
//    // 4. Najlepiej oceniany produkt w kategorii
//    public Optional<Product> bestRatedInCategory(String category) {
//        return products.stream()
//                .filter(p -> p.category().equals(category))
//                .max(comparingDouble(Product::rating));
//    }
//
//    // 5. Strona wyników posortowana po nazwie
//    public List<Product> page(int pageNumber, int pageSize) {
//        if (pageNumber < 1 || pageSize < 1) {
//            throw new IllegalArgumentException("Nieprawidłowa strona");
//        }
//
//        return products.stream()
//                .sorted(comparing(Product::name))
//                .skip((long) (pageNumber - 1) * pageSize)
//                .limit(pageSize)
//                .toList();
//    }
//
//    // 6a. Czy każdy produkt ma ocenę powyżej zera
//    public boolean allRated() {
//        return products.stream()
//                .allMatch(p -> p.rating() > 0);
//    }
//
//    // 6b. Czy jakikolwiek produkt ma zerowy stan
//    public boolean hasOutOfStock() {
//        return products.stream()
//                .anyMatch(p -> p.stock() == 0);
//    }
//
//    // 7. Unikalne kategorie
//    public String categoryList() {
//        return products.stream()
//                .map(Product::category)
//                .distinct()
//                .collect(joining(", ", "[", "]"));
//    }
//
//    // 8. Produkty pogrupowane po kategorii
//    public Map<String, List<Product>> byCategory() {
//        return products.stream()
//                .collect(groupingBy(Product::category));
//    }
//
//    // 9. Liczba produktów w każdej kategorii
//    public Map<String, Long> countByCategory() {
//        return products.stream()
//                .collect(groupingBy(Product::category, counting()));
//    }
//
//    // 10. Średnia ocena w każdej kategorii
//    public Map<String, Double> averageRatingByCategory() {
//        return products.stream()
//                .collect(groupingBy(
//                        Product::category,
//                        averagingDouble(Product::rating)
//                ));
//    }
//
//    // 11. Nazwy produktów według kategorii
//    public Map<String, List<String>> productNamesByCategory() {
//        return products.stream()
//                .collect(groupingBy(
//                        Product::category,
//                        mapping(Product::name, toList())
//                ));
//    }
//
//    // 12. Najdroższy produkt w każdej kategorii
//    public Map<String, Optional<Product>> mostExpensiveByCategory() {
//        return products.stream()
//                .collect(groupingBy(
//                        Product::category,
//                        maxBy(comparing(Product::price))
//                ));
//    }
//
//    // 13. Podział według dostępności
//    public Map<Boolean, List<Product>> splitByAvailability() {
//        return products.stream()
//                .collect(partitioningBy(p -> p.stock() > 0));
//    }
//
//    // 14. Wartość magazynu według kategorii
//    public TreeMap<String, BigDecimal> stockValueByCategory() {
//        return products.stream()
//                .collect(groupingBy(
//                        Product::category,
//                        TreeMap::new,
//                        reducing(
//                                BigDecimal.ZERO,
//                                p -> p.price().multiply(BigDecimal.valueOf(p.stock())),
//                                BigDecimal::add
//                        )
//                ));
//    }
//
//    // 15. Wszystkie zamówione produkty bez duplikatów
//    public List<Product> allOrderedProducts() {
//        return orders.stream()
//                .flatMap(order -> order.lines().stream())
//                .map(OrderLine::product)
//                .distinct()
//                .toList();
//    }
//
//    // 16. Wartość jednego zamówienia
//    public BigDecimal orderTotal(Order order) {
//        return order.lines().stream()
//                .map(line -> line.product().price().multiply(BigDecimal.valueOf(line.quantity())))
//                .reduce(BigDecimal.ZERO, BigDecimal::add);
//    }
//
//    // 17. Przychód według klienta
//    public Map<String, BigDecimal> revenueByCustomer() {
//        return orders.stream()
//                .collect(toMap(Order::customer, this::orderTotal, BigDecimal::add));
//    }
//
//    // 18. Liczba sprzedanych sztuk według SKU
//    public Map<String, Integer> unitsSoldByProduct() {
//        return orders.stream()
//                .flatMap(order -> order.lines().stream())
//                .collect(groupingBy(
//                        line -> line.product().sku(),
//                        summingInt(OrderLine::quantity)
//                ));
//    }
//
//    // 19. Trzy najlepiej sprzedające się produkty
//    public List<Product> top3BestSelling() {
//        Map<String, Integer> sold = unitsSoldByProduct();
//
//        return allOrderedProducts().stream()
//                .sorted((p1, p2) -> sold.get(p2.sku()).compareTo(sold.get(p1.sku())))
//                .limit(3)
//                .toList();
//    }
//
//    // 20. Zamówienie o najwyższej wartości
//    public Optional<Order> largestOrder() {
//        return orders.stream()
//                .max(comparing(this::orderTotal));
//    }
//
//    // 21. Statystyki stanów magazynowych
//    public IntSummaryStatistics stockStatistics() {
//        return products.stream()
//                .mapToInt(Product::stock)
//                .summaryStatistics();
//    }
//
//    // 22. Statystyki cen według kategorii
//    public Map<String, DoubleSummaryStatistics> priceStatsByCategory() {
//        return products.stream()
//                .collect(groupingBy(
//                        Product::category,
//                        summarizingDouble(p -> p.price().doubleValue())
//                ));
//    }
//
//    // 23. Raport tekstowy
//    public String textReport() {
//        return byCategory().entrySet().stream()
//                .map(entry -> {
//                    List<Product> list = entry.getValue();
//
//                    double average = list.stream()
//                            .mapToDouble(Product::rating)
//                            .average()
//                            .orElseThrow();
//
//                    Product mostExpensive = list.stream()
//                            .max(comparing(Product::price))
//                            .orElseThrow();
//
//                    return entry.getKey() + ": " + list.size()
//                            + " produktów, średnia ocena " + String.format(Locale.ROOT, "%.1f", average)
//                            + ", najdroższy: " + mostExpensive.name();
//                })
//                .collect(joining("\n"));
//    }
//}
