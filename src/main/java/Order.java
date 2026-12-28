import java.math.BigDecimal;
import java.util.List;

public record Order(String id, Customer customer, List<Product> items) {

    public Order {
        items = List.copyOf(items);
    }

    public BigDecimal total() {
        BigDecimal sum = BigDecimal.ZERO;

        for (Product item : items) {
            sum = sum.add(item.price());
        }

        return sum;
    }
}