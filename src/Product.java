
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

abstract public class Product implements Identifiable<String> {

    static final double DEFAULT_VAT_RATE = 0.23;
    private static int createdCount = 0;

    private final String sku;
    private final String name;
    private double netPrice;
    private final List<String> tags = new ArrayList<>();
    private final Category category;

//    public Product(String sku, String name, double netPrice) {
//
//        if (sku == null || sku.isBlank()) {
//            throw new IllegalArgumentException("SKU cannot be blank");
//        }
//
//        if (name == null || name.isBlank()) {
//            throw new IllegalArgumentException("Name cannot be blank");
//        }
//
//        if (netPrice <= 0) {
//            throw new IllegalArgumentException("Price must be positive");
//        }
//
//        this.sku = sku.trim().toUpperCase();
//        this.name = name.trim();
//        this.netPrice = netPrice;
//    }

    public Product(String sku, String name, double netPrice, Category category) {

        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be blank");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        if (netPrice <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        this.sku = sku.trim().toUpperCase();
        this.name = name.trim();
        this.netPrice = netPrice;
        this.category = category;
        createdCount++;
    }

//    public static Product of(String sku, String name, double netPrice) {
//        return new Product(sku, name, netPrice);
//    }

//    public static Product fromCsvLine(String line) {
//        if (line == null) {
//            throw new IllegalArgumentException("Cannot parse line " + line);
//        }
//
//        String[] parts = line.split(";");
//
//        if (parts.length != 3) {
//            throw new IllegalArgumentException("Cannot parse line " + line);
//        }
//
//        try {
//            return of(parts[0].trim(), parts[1].trim(), Double.parseDouble(parts[2].trim()));
//        } catch (IllegalArgumentException e) {
//            throw new IllegalArgumentException("Cannot parse line " + line);
//        }
//    }

//    public Product(Product other) {
//        this(other.sku, other.name, other.netPrice);
//        this.tags.addAll(other.tags);
//    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getNetPrice() {
        return netPrice;
    }

    public static int getCreatedCount() {
        return createdCount;
    }

    public String getDescription() {
        return String.format("%s — %.2f zł", getName(), getNetPrice());
    }

    public void raisePriceBy(double percent) {

        if (percent <= 0) {
            throw new IllegalArgumentException("Percent must be positive");
        }

        netPrice += netPrice * percent / 100;
    }

    public void applyDiscount(double percent) {

        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100"
            );
        }

        double newPrice = netPrice - netPrice * percent / 100;

        if (newPrice < 0.01) {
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

        tags.add(tag.trim().toLowerCase());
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

    public double getGrossPrice() {
        return category.calcaulateGross(netPrice);
    }

    abstract public double getShippingCost();

    public Category getCategory() {
        return category;
    }

    public final String getLabel() {
        return String.format(
                "%s [%s] — %.2f zł (z wysyłką %.2f zł)",
                name,
                getCategory(),
                getGrossPrice(),
                getTotalPrice()
        );
    }

    final double getTotalPrice() {
        return getGrossPrice() + getShippingCost();
    }

    @Override
    public String getId() {
        return sku;
    }

    @Override
    public String toString() {

        return String.format(
                "%s %s — netto %.2f / brutto %.2f zł %s",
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
