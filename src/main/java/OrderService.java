import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public class OrderService {

    private final Catalog catalog;
    private final PriceList priceList;
    private final OrderQueue queue;

    public OrderService(Catalog catalog, PriceList priceList, OrderQueue queue) {
        this.catalog = catalog;
        this.priceList = priceList;
        this.queue = queue;
    }

    public BigDecimal calculateTotal(LegacyOrder o) {
        BigDecimal sum = BigDecimal.ZERO;

        for (String sku : o.skus()) {
            Product p = catalog.findBySku(sku)
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Brak produktu: " + sku
                            )
                    );

            sum = sum.add(p.price());
        }

        BigDecimal rate = priceList.getDiscountFor(o.skus().size())
                .movePointLeft(2);

        return sum.multiply(BigDecimal.ONE.subtract(rate))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public List<String> findUnavailableSkus(LegacyOrder o) {
        Set<String> available = catalog.getSkus();

        return o.skus().stream()
                .filter(sku -> !available.contains(sku))
                .toList();
    }

    public Map<String, Long> countProductsInPendingOrders() {
        Map<String, Long> counts = new TreeMap<>();

        for (LegacyOrder o : queue.getPendingOrders()) {
            for (String sku : o.skus()) {
                counts.merge(sku, 1L, Long::sum);
            }
        }

        return counts;
    }
}