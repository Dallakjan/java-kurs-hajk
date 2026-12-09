import lombok.Getter;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

@Getter
public abstract class Product implements Identifiable<String>, Comparable<Product> {

    private final String sku;
    private final String name;
    private final Money price;
    private final Category category;

    private int stock;
    private final Supplier supplier;

    public Product(String sku, String name, Money price, Category category) {
        this(sku, name, price, category, 0, null);
    }

    public Product(String sku, String name, Money price, Category category,
                   int stock, Supplier supplier) {

        if (sku == null || sku.isBlank()) {
            throw new ShopException("SKU cannot be blank");
        }

        if (name == null || name.isBlank()) {
            throw new ShopException("Name cannot be blank");
        }

        if (price == null || price.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPriceException(
                    price == null ? null : price.amount()
            );
        }

        this.sku = sku.trim().toUpperCase(Locale.ROOT);
        this.name = name.trim();
        this.price = price;
        this.category = Objects.requireNonNull(category);
        this.stock = stock;
        this.supplier = supplier;
    }

    public Optional<Supplier> findSupplier() {
        return Optional.ofNullable(supplier);
    }

    public Money getGrossPrice() {
        return category.calculateGross(price);
    }

    public abstract Money getShippingCost();

    public abstract String getLabel();

    public final Money getTotalPrice() {
        return getGrossPrice().add(getShippingCost());
    }

    public void checkStock(int requested) {
        if (requested > stock) {
            throw new OutOfStockException(sku, requested, stock);
        }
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