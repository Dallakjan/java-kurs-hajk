import java.util.*;
import java.util.function.Predicate;

public class Catalog {

    private final List<Product> insertionOrder = new ArrayList<>();
    private final Set<String> categories = new LinkedHashSet<>();
    private final Map<String, Product> bySku = new HashMap<>();

    public void add(Product p) {
        if (bySku.putIfAbsent(p.sku(), p) != null) {
            throw new IllegalArgumentException(
                    "Powtórzony SKU: " + p.sku()
            );
        }

        insertionOrder.add(p);
        categories.add(p.category());
    }

    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(bySku.get(sku));
    }

    public List<Product> findByCategory(String cat) {
        return insertionOrder.stream()
                .filter(p -> p.category().equals(cat))
                .sorted(Comparator.comparing(Product::price))
                .toList();
    }

    public Set<String> getCategories() {
        return new LinkedHashSet<>(categories);
    }

    public List<Product> sortedByName() {
        return insertionOrder.stream()
                .sorted()
                .toList();
    }

    public List<Product> sortedByPriceDesc() {
        return insertionOrder.stream()
                .sorted(Comparator.comparing(Product::price).reversed())
                .toList();
    }

    public int size() {
        return insertionOrder.size();
    }

    public void removeExpired(Predicate<Product> condition) {
        if (insertionOrder.removeIf(condition)) {
            bySku.clear();
            categories.clear();

            for (Product p : insertionOrder) {
                bySku.put(p.sku(), p);
                categories.add(p.category());
            }
        }
    }

    public Set<String> getSkus() {
        return Set.copyOf(bySku.keySet());
    }
}