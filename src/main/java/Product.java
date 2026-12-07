import lombok.Getter;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Objects;

@Getter
public abstract class Product implements Identifiable<String>, Comparable<Product> {

    private final String sku;
    private final String name;
    private final Money price;
    private final Category category;

    public Product(String sku, String name, Money price, Category category) {

        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be blank");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        if (price == null || price.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        this.sku = sku.trim().toUpperCase(Locale.ROOT);
        this.name = name.trim();
        this.price = price;
        this.category = Objects.requireNonNull(category);
    }

    public Money getGrossPrice() {
        return category.calculateGross(price);
    }

    public abstract Money getShippingCost();

    public abstract String getLabel();

    public final Money getTotalPrice() {
        return getGrossPrice().add(getShippingCost());
    }

    @Override
    public String getId() {
        return sku;
    }

    @Override
    public int compareTo(Product other) {
        return sku.compareTo(other.sku);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Product other && sku.equals(other.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }
}
