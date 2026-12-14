public class DigitalLegacyProduct extends LegacyProduct {

    private String downloadUrl;

    public DigitalLegacyProduct(String sku, String name, Money netPrice, String downloadUrl) {
        this(sku, name, netPrice, downloadUrl, 0, null);
    }

    public DigitalLegacyProduct(String sku, String name, Money netPrice,
                                String downloadUrl, int stock, Supplier supplier) {
        super(sku, name, netPrice, Category.ELECTRONICS, stock, supplier);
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