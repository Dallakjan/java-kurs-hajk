public class Electronics extends LegacyProduct {

    private int warrantyMonths;

    public Electronics(String sku, String name, Money netPrice, int warrantyMonths) {
        this(sku, name, netPrice, warrantyMonths, 0, null);
    }

    public Electronics(String sku, String name, Money netPrice,
                       int warrantyMonths, int stock, Supplier supplier) {
        super(sku, name, netPrice, Category.ELECTRONICS, stock, supplier);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public Money getShippingCost() {
        String currency = getPrice().currency();

        if (getGrossPrice().isGreaterThan(Money.of("2000", currency))) {
            return Money.zero(currency);
        }

        return Money.of("19.99", currency);
    }

    @Override
    public String getLabel() {
        return getName() + " — " + getTotalPrice()
                + " (gwarancja " + warrantyMonths + " mies.)";
    }
}