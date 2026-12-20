import java.math.BigDecimal;
import java.util.Objects;

public record Product(String sku, String name, String category, BigDecimal price, int stock,
                      double rating) implements Comparable<Product> {

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Product other && Objects.equals(sku, other.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(sku);
    }

    @Override
    public int compareTo(Product other) {
        return name.compareTo(other.name);
    }
}