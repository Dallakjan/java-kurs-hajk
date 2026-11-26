public class DigitalProduct extends Product {

    private String downloadUrl;

    public DigitalProduct(Product product, String downloadUrl) {
        super(product);
        this.downloadUrl = downloadUrl;
    }

    public String getDownloadUrl() {
        return downloadUrl;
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
