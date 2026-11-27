import java.time.LocalDate;

public class FoodProduct extends Product implements Perishable {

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
    public boolean isExpired() {
        return LocalDate.parse(expiryDate).isBefore(LocalDate.now());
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
