
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Product {

    private final String sku;
    private final String name;
    private double netPrice;
    private final List<String> tags = new ArrayList<>();

    public Product(String sku, String name, double netPrice) {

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
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getNetPrice() {
        return netPrice;
    }

    public void raisePriceBy(double percent) {

        if (percent <= 0) {
            throw new IllegalArgumentException("Percent must be positive");
        }

        this.netPrice += this.netPrice * percent / 100;
    }

    public void applyDiscount(double percent) {

        if (percent <= 0 || percent >= 100) {
            throw new IllegalArgumentException(
                    "Discount must be between 0 and 100"
            );
        }

        double newPrice = this.netPrice - this.netPrice * percent / 100;

        if (newPrice < 0.01) {
            throw new IllegalArgumentException(
                    "Price cannot be lower than 0.01"
            );
        }

        this.netPrice = newPrice;
    }

    public void addTag(String tag) {

        if (tag == null || tag.isBlank()) {
            throw new IllegalArgumentException("Tag cannot be blank");
        }

        this.tags.add(tag.trim().toLowerCase());
    }

    public List<String> getTags() {
        return new ArrayList<>(tags);
    }

    public double getGrossPrice() {
        return this.netPrice * 1.23;
    }

    @Override
    public String toString() {

        return String.format(
                "%s %s — %.2f zł %s",
                sku,
                name,
                getGrossPrice(),
                tags
        );
    }
}
