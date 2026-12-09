import java.util.Comparator;
import java.util.Objects;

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

    public void add(Product product, int quantity) {
        Objects.requireNonNull(product);
        if (quantity <= 0) {
            throw new IllegalArgumentException("Ilość musi być dodatnia");
        }
        if (!products.isEmpty() && !products.get(0).getPrice().currency()
                .equals(product.getPrice().currency())) {
            throw new IllegalArgumentException("Waluty się nie zgadzają");
        }

        // Każdy wpis na liście oznacza jedną sztukę.
        for (int i = 0; i < quantity; i++) {
            products.add(product);
        }
    }

    public List<Product> getSortedBy(Comparator<Product> comparator) {
        List<Product> sorted = new ArrayList<>(products);
        sorted.sort(comparator);
        return sorted;
    }

    public void remove(String sku) {
        products.removeIf(p -> p.getSku().equalsIgnoreCase(sku));
    }

    public Money getTotal() {
        String currency = products.isEmpty() ? "PLN" : products.get(0).getPrice().currency();
        Money total = Money.zero(currency);

        for (Product p : products) {
            total = total.add(getPriceAfterDiscount(p));
        }

        return total;
    }

    public String generateReceipt() {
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
