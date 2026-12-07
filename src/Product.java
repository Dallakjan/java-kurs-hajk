
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public abstract class Product implements Identifiable<String> {

    static final double DEFAULT_VAT_RATE = 0.23;
    private static int createdCount = 0;

    private final String sku;
    private final String name;
    private Money netPrice;
    private final List<String> tags = new ArrayList<>();
    private final Category category;

    public Product(String sku, String name, Money netPrice, Category category) {

        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be blank");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        if (netPrice == null || netPrice.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        this.sku = sku.trim().toUpperCase(Locale.ROOT);
        this.name = name.trim();
        this.netPrice = netPrice;
        this.category = category;

        createdCount++;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public Money getNetPrice() {
        return netPrice;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public String getDescription() {
        return String.format("%s — %s", getName(), getNetPrice());
    }

    public void raisePriceBy(double percent) {
        if (percent <= 0) {
            throw new IllegalArgumentException("Percent must be positive");
        }

        netPrice = netPrice.add(netPrice.applyPercent(percent));
    }

    public void applyDiscount(double percent) {
        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100"
            );
        }

        Money newPrice = netPrice.subtract(
                netPrice.applyPercent(percent)
        );

        if (newPrice.amount().compareTo(new BigDecimal("0.01")) < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be lower than 0.01"
            );
        }

        netPrice = newPrice;
    }

    public void addTag(String tag) {
        if (tag == null || tag.isBlank()) {
            throw new IllegalArgumentException("Tag cannot be blank");
        }

        tags.add(tag.trim().toLowerCase(Locale.ROOT));
    }

    public Product addTags(String... tags) {
        for (String tag : tags) {
            addTag(tag);
        }

        return this;
    }

    public List<String> getTags() {
        return new ArrayList<>(tags);
    }

    public Money getGrossPrice() {
        return category.calculateGross(netPrice);
    }

    public abstract Money getShippingCost();

    public Category getCategory() {
        return category;
    }

    public final String getLabel() {
        return String.format(
                "%s [%s] — %s (z wysyłką %s)",
                name,
                getCategory(),
                getGrossPrice(),
                getTotalPrice()
        );
    }

    final Money getTotalPrice() {
        return getGrossPrice().add(getShippingCost());
    }

    @Override
    public String getId() {
        return sku;
    }

    @Override
    public String toString() {
        return String.format(
                "%s %s — netto %s / brutto %s %s",
                sku,
                name,
                netPrice,
                getGrossPrice(),
                tags
        );
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;

        return sku.equals(product.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }
}
