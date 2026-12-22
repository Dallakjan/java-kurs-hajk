import java.util.Comparator;
import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private final LegacyDiscountPolicy discountPolicy;
    private final List<LegacyProduct> legacyProducts = new ArrayList<>();

    public ShoppingCart(LegacyDiscountPolicy discountPolicy) {
        if (discountPolicy == null) {
            throw new NullPointerException(
                    "Polityka rabatowa nie może być null"
            );
        }

        this.discountPolicy = discountPolicy;
    }

    public void add(LegacyProduct legacyProduct, int quantity) {
        Objects.requireNonNull(legacyProduct);

        if (quantity <= 0) {
            throw new ShopException("Ilość musi być dodatnia");
        }

        if (!legacyProducts.isEmpty() && !legacyProducts.get(0).getPrice().currency()
                .equals(legacyProduct.getPrice().currency())) {
            throw new ShopException("Waluty się nie zgadzają");
        }

        for (int i = 0; i < quantity; i++) {
            legacyProducts.add(legacyProduct);
        }
    }

    public List<LegacyProduct> getSortedBy(Comparator<LegacyProduct> comparator) {
        List<LegacyProduct> sorted = new ArrayList<>(legacyProducts);
        sorted.sort(comparator);
        return sorted;
    }

    public void remove(String sku) {
        legacyProducts.removeIf(p -> p.getSku().equalsIgnoreCase(sku));
    }

    public Money getTotal() {
        String currency = legacyProducts.isEmpty() ? "PLN" : legacyProducts.get(0).getPrice().currency();
        Money total = Money.zero(currency);

        for (LegacyProduct p : legacyProducts) {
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

        for (LegacyProduct legacyProduct : legacyProducts) {

            Money originalPrice = legacyProduct.getTotalPrice();
            Money finalPrice = getPriceAfterDiscount(legacyProduct);

            receipt.append(String.format(
                    "%s (%s): %s -> %s%n",
                    legacyProduct.getName(),
                    legacyProduct.getSku(),
                    originalPrice,
                    finalPrice
            ));
        }

        receipt.append("----------------------------------------\n");
        receipt.append(String.format("Razem: %s%n", getTotal()));

        return receipt.toString();
    }

    private Money getPriceAfterDiscount(LegacyProduct legacyProduct) {
        Money price = legacyProduct.getTotalPrice();

        if (discountPolicy.appliesTo(legacyProduct)) {
            return discountPolicy.apply(price);
        }

        return price;
    }
}
