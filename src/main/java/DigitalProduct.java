
public class DigitalProduct extends Product {

    private String downloadUrl;

    public DigitalProduct(String sku, String name, Money netPrice, String downloadUrl) {
        super(sku, name, netPrice, Category.ELECTRONICS);
        this.downloadUrl = downloadUrl;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    @Override
    public String getLabel() {
        return getName() + " — " + getTotalPrice() + " (plik do pobrania)";
    }

    @Override
    public Money getShippingCost() {
        return Money.zero(getPrice().currency());
    }
}
