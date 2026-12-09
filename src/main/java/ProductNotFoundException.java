import lombok.Getter;

@Getter
public class ProductNotFoundException extends ShopException {

    private final String sku;

    public ProductNotFoundException(String sku) {
        super("Brak produktu o SKU: " + sku);
        this.sku = sku;
    }
}