public class DigitalProduct extends Product {

    private String downloadUrl;

    public DigitalProduct(String sku, String name, double netPrice, String downloadUrl) {
        super(sku, name, netPrice);
        this.downloadUrl = downloadUrl;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    @Override
    public String getCategory() {
        return "Digital Product";
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (plik do pobrania)";
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    @Override
    public double getShippingCost() {
        return 0;
    }
}
