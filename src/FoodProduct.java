public class FoodProduct extends Product {

    private String expiryDate;

    public FoodProduct(Product product, String expiryDate) {
        super(product);
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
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
