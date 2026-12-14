
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Warehouse<T extends Identifiable<String>> {

    private final List<T> products = new ArrayList<>();

    public void add(T item) {
        products.add(item);
    }

    public Optional<T> findById(String id) {
        for (T product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                return Optional.of(product);
            }
        }

        return Optional.empty();
    }

    public List<T> findAll() {
        return new ArrayList<>(products);
    }

    public void remove(String id) {
        products.removeIf(
                product -> product.getId().equalsIgnoreCase(id)
        );
    }

    public int count() {
        return products.size();
    }

    static <T extends Comparable<T>> List<T> sortedCopy(List<T> list) {
        List<T> sorted = new ArrayList<>(list);

        Collections.sort(sorted);

        return sorted;
    }

    static Money sumPrices(List<? extends LegacyProduct> products) {
        String currency = products.isEmpty() ? "PLN" : products.get(0).getPrice().currency();
        Money sum = Money.zero(currency);

        for (LegacyProduct legacyProduct : products) {
            sum = sum.add(legacyProduct.getGrossPrice());
        }

        return sum;
    }
}
