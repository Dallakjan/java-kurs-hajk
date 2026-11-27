import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private final DiscountPolicy discountPolicy;
    private final List<Product> products = new ArrayList<>();

    public ShoppingCart(DiscountPolicy discountPolicy) {

        if (discountPolicy == null) {
            throw new IllegalArgumentException("Polityka rabatowa nie może być null");
        }

        this.discountPolicy = discountPolicy;
    }

    public void add(Product product) {
        products.add(product);
    }

    public void remove(String sku) {
        products.removeIf(product -> product.getSku().equalsIgnoreCase(sku));
    }

    public double getTotal() {
        double total = 0;

        for (Product product : products) {
            total += discountedPrice(product);
        }

        return total;
    }

    public String getReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("Paragon — ").append(discountPolicy.getName()).append('\n');
        receipt.append("----------------------------------------\n");
        for (Product product : products) {
            receipt.append(String.format("%s (%s): %.2f zł -> %.2f zł%n",
                    product.getName(), product.getSku(), product.getGrossPrice(), discountedPrice(product)));
        }
        receipt.append("----------------------------------------\n");
        receipt.append(String.format("Razem: %.2f zł", getTotal()));
        return receipt.toString();
    }

    private double discountedPrice(Product product) {
        double price = product.getGrossPrice();
        return discountPolicy.appliesTo(product) ? discountPolicy.apply(price) : price;
    }
}
