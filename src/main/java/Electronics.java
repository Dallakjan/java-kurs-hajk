
public class Electronics extends Product {

    private int warrantyMonths;

    public Electronics(String sku, String name, Money netPrice, int warrantyMonths) {
        super(sku, name, netPrice, Category.ELECTRONICS);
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
        String currency = getNetPrice().currency();

        if (getGrossPrice().isGreaterThan(Money.of("2000", currency))) {
            return Money.zero(currency);
        }

        return Money.of("19.99", currency);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (gwarancja " + warrantyMonths + " mies.)";
    }
}
