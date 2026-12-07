
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private final DiscountPolicy discountPolicy;
    private final List<Product> products = new ArrayList<>();

    public ShoppingCart(DiscountPolicy discountPolicy) {
        if (discountPolicy == null) {
            throw new NullPointerException(
                    "Polityka rabatowa nie może być null"
            );
        }

        this.discountPolicy = discountPolicy;
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public void remove(String sku) {
        products.removeIf(p -> p.getSku().equalsIgnoreCase(sku));
    }

    public Money getTotal() {
        Money total = Money.zero("PLN");

        for (Product p : products) {
            total = total.add(getPriceAfterDiscount(p));
        }

        return total;
    }

    public String getReceipt() {
        StringBuilder receipt = new StringBuilder();

        receipt.append("Paragon — ")
                .append(discountPolicy.getName())
                .append('\n');

        receipt.append("----------------------------------------\n");

        for (Product product : products) {

            Money originalPrice = product.getTotalPrice();
            Money finalPrice = getPriceAfterDiscount(product);

            receipt.append(String.format(
                    "%s (%s): %s -> %s%n",
                    product.getName(),
                    product.getSku(),
                    originalPrice,
                    finalPrice
            ));
        }

        receipt.append("----------------------------------------\n");
        receipt.append(String.format("Razem: %s%n", getTotal()));

        return receipt.toString();
    }

    private Money getPriceAfterDiscount(Product product) {
        Money price = product.getTotalPrice();

        if (discountPolicy.appliesTo(product)) {
            return discountPolicy.apply(price);
        }

        return price;
    }
}
