
import java.time.LocalDate;

public class FoodProduct extends Product implements Perishable {

    private String expiryDate;

    public FoodProduct(String sku, String name, Money netPrice, String expiryDate) {
        super(sku, name, netPrice, Category.GROCERIES);
        this.expiryDate = expiryDate;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String getLabel() {
        return getName() + " — " + getTotalPrice() + " (termin: " + expiryDate + ")";
    }

    @Override
    public Money getShippingCost() {
        return Money.of("29.99", getPrice().currency());
    }

    @Override
    public boolean isExpired() {
        return LocalDate.parse(expiryDate).isBefore(LocalDate.now());
    }
}
