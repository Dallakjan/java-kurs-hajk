import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Warehouse<T extends Identifiable<String>> {

    private final List<T> products = new ArrayList<>();

//    public void add(Product product) {
//        products.add(product);
//    }

    public void add(T item) {
        products.add(item);
    }

//    public Product findBySku(String sku) {
//        for (Product product : products) {
//            if (product.getSku().equalsIgnoreCase(sku)) {
//                return product;
//            }
//        }
//        return null;
//    }

    public Optional<T> findById(String id) {
        for (T product : products) {
            if (product.getId().equalsIgnoreCase(id)) {
                return Optional.of(product);
            }
        }
        return Optional.empty();
    }

//    public List<Product> getAll() {
//        return new ArrayList<>(products);
//    }

    public List<T> findAll() {
        return new ArrayList<>(products);
    }

    public void remove(String id) {
        products.removeIf(product -> product.getId().equalsIgnoreCase(id));
    }

//
//    public String getTotalValue() {
//        double sum = 0;
//        for (Product product : products) {
//            sum += product.getGrossPrice();
//        }
//        return String.format("%.2f zł", sum);
//    }

    public int count() {
        return products.size();
    }

    static <T extends Comparable<T>> List<T> sortedCopy(List<T> list) {
        List<T> sorted = new ArrayList<>(list);
        Collections.sort(sorted);
        return sorted;
    }

    static double sumPrices(List<? extends Product> products) {
        double sum = 0;
        for (Product product : products) {
            sum += product.getGrossPrice();
        }
        return sum;
    }

}