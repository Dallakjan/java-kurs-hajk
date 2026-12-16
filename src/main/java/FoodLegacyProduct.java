import java.time.LocalDate;

public class FoodLegacyProduct extends LegacyProduct implements Perishable {

    private String expiryDate;

    public FoodLegacyProduct(String sku, String name, Money netPrice, String expiryDate) {
        this(sku, name, netPrice, expiryDate, 0, null);
    }

    public FoodLegacyProduct(String sku, String name, Money netPrice,
                             String expiryDate, int stock, Supplier supplier) {
        super(sku, name, netPrice, Category.GROCERIES, stock, supplier);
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
        return getName() + " — " + getTotalPrice()
                + " (termin: " + expiryDate + ")";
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