import java.math.BigDecimal;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {

        Product mouse = new Product("MYSZ-001", "Mysz", new BigDecimal("100"), 8, "ELEKTRONIKA");

        List<Product> products = List.of(mouse,

                new Product("KABL-002", "Kabel", new BigDecimal("25"), 10, "ELEKTRONIKA"),

                new Product("EKRA-003", "Monitor", new BigDecimal("1000"), 2, "ELEKTRONIKA"),

                new Product("LAPT-004", "Laptop", new BigDecimal("3200"), 3, "ELEKTRONIKA"),

                new Product("PAP-05", "Papier", new BigDecimal("18"), 0, "BIURO"),

                new Product("FOTE-006", "Fotel", new BigDecimal("450"), 4, "BIURO"));

        // CZĘŚĆ 1 - Predicate

        show("Dostępne i tanie", products, ProductFilters.IN_STOCK.and(ProductFilters.CHEAP));

        show("Tanie albo drogie", products, ProductFilters.CHEAP.or(ProductFilters.EXPENSIVE));

        show("Niedostępne", products, ProductFilters.IN_STOCK.negate());

        show("Dostępna elektronika 100–1000 zł", products, ProductFilters.IN_STOCK.and(p -> "ELEKTRONIKA".equals(p.category())).and(ProductFilters.priceBetween(new BigDecimal("100"), new BigDecimal("1000"))));

        show("Błędny SKU", products, ProductFilters.HAS_VALID_SKU.negate());

        show("Co najmniej 5 sztuk", products, ProductFilters.stockAtLeast(5));

        // CZĘŚĆ 2 - Function

        Function<Product, String> shippingFirst = PriceCalculator.BASE_PRICE.andThen(PriceCalculator.WITH_SHIPPING).andThen(PriceCalculator.WITH_VAT).andThen(PriceCalculator.FORMAT);

        Function<Product, String> discountedLabel = PriceCalculator.BASE_PRICE.andThen(PriceCalculator.discount(new BigDecimal("10"))).andThen(PriceCalculator.WITH_VAT).andThen(PriceCalculator.WITH_SHIPPING).andThen(PriceCalculator.FORMAT);

        System.out.println("VAT, wysyłka: " + PriceCalculator.fullPriceLabel.apply(mouse));

        System.out.println("Wysyłka, VAT: " + shippingFirst.apply(mouse));

        System.out.println("Rabat 10%, VAT, wysyłka: " + discountedLabel.apply(mouse));

        // CZĘŚĆ 3 - Consumer i Supplier

        Customer customer = new Customer("C1", "Anna", "anna@example.com", true, 12);

        OrderProcessor processor = new OrderProcessor();

        Order order = processor.createOrder(customer, List.of(mouse, mouse, mouse, mouse, mouse, mouse), processor.generateOrderId);

        processor.buildPipeline(true, true).accept(order);

        Order second = processor.createOrder(customer, List.of(mouse), processor.generateOrderId);

        processor.buildPipeline(false, false).accept(second);

        System.out.println("Dziennik: " + processor.getAuditLog());

        // CZĘŚĆ 4 - DiscountPolicy

        DiscountPolicy premium = o -> o.customer().premium() ? o.total().multiply(new BigDecimal("0.10")) : BigDecimal.ZERO;

        DiscountPolicy above500 = o -> o.total().compareTo(new BigDecimal("500")) > 0 ? o.total().multiply(new BigDecimal("0.05")) : BigDecimal.ZERO;

        DiscountPolicy moreThanFive = o -> o.items().size() > 5 ? new BigDecimal("20") : BigDecimal.ZERO;

        DiscountPolicy combined = DiscountPolicy.none().andThen(premium).andThen(above500).andThen(moreThanFive);

        BigDecimal discount = combined.apply(order);

        System.out.println(order.id() + " przed rabatem: " + PriceCalculator.FORMAT.apply(order.total()));

        System.out.println("Łączny rabat: " + PriceCalculator.FORMAT.apply(discount));

        System.out.println("Po rabacie: " + PriceCalculator.FORMAT.apply(order.total().subtract(discount)));
    }

    private static void show(String label, List<Product> products, Predicate<Product> condition) {
        System.out.print(label + ": ");

        ProductFilters.filter(products, condition).stream().map(Product::name).forEach(name -> System.out.print(name + " "));

        System.out.println();
    }
}