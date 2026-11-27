import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = List.of(
                new Electronics(Product.of("ELEC-001", "Laptop", 3999.00), 24),
                new Electronics(Product.of("ELEC-002", "Myszka", 99.00), 12),
                new FoodProduct(Product.of("FOOD-001", "Ser", 25.00), "2027-12-31"),
                new DigitalProduct(Product.of("DIG-001", "E-book", 29.00), "https://example.com/ebook"),
                Product.of("HOME-001", "Kubek", 19.99)
        );

        List<DiscountPolicy> policies = List.of(
                new NoDiscount(),
                new PercentageDiscount(15),
                new ElectronicsOnlyDiscount()
        );

        for (DiscountPolicy policy : policies) {
            ShoppingCart cart = new ShoppingCart(policy);
            for (Product product : products) {
                cart.add(product);
            }
            System.out.println(cart.getReceipt());
            System.out.println();
        }
    }
}
