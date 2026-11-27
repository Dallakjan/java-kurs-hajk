import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private final DiscountPolicy discountPolicy;
    private final List<Product> products = new ArrayList<>();

    public ShoppingCart(DiscountPolicy discountPolicy) {
        if (discountPolicy == null) {
            throw new NullPointerException("Polityka rabatowa nie może być null ");
        }

        this.discountPolicy = discountPolicy;
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public void remove(String sku) {
        products.removeIf(p -> p.getSku().equals(sku.toUpperCase()));
    }

    public double getTotal() {
        double total = 0;

        for (Product p : products) {
            total += getPriceAfterDiscount(p);
        }

        return total;
    }

    public String getReceipt() {
        StringBuilder receipt = new StringBuilder();
        receipt.append("Paragon — ").append(discountPolicy.getName()).append('\n');
        receipt.append("----------------------------------------\n");
        for (Product product : products) {
            double originalPrice = product.getGrossPrice();
            double finalPrice = getPriceAfterDiscount(product);
            receipt.append(String.format("%s (%s): %.2f zł -> %.2f zł%n",
                    product.getName(), product.getSku(), originalPrice, finalPrice));
        }
        receipt.append("----------------------------------------\n");
        receipt.append(String.format("Razem: %.2f zł \n", getTotal()));
        return receipt.toString();
    }

    private double getPriceAfterDiscount(Product product) {
        double price = product.getGrossPrice();
        if (discountPolicy.appliesTo(product)) {
            return discountPolicy.apply(price);
        }
        return price;
    }
}
