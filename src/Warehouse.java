import java.util.ArrayList;
import java.util.List;

public class Warehouse {

    private final List<Product> products = new ArrayList<>();

    public void add(Product product) {
        products.add(product);
    }

    public Product findBySku(String sku) {
        for (Product product : products) {
            if (product.getSku().equalsIgnoreCase(sku)) {
                return product;
            }
        }
        return null;
    }

    public List<Product> getAll() {
        return new ArrayList<>(products);
    }

    public String getTotalValue() {
        double sum = 0;
        for (Product product : products) {
            sum += product.getGrossPrice();
        }
        return String.format("%.2f zł", sum);
    }

    public int count() {
        return products.size();
    }
}