public class FoodProduct extends Product {

    private String expiryDate;

    public FoodProduct(String sku, String name, double netPrice, String expiryDate) {
        super(sku, name, netPrice);
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String getCategory() {
        return "Food Product";
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (termin: " + expiryDate + ")";
    }

    @Override
    public double getShippingCost() {
        return 29.99;
    }
}
