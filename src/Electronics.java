public class Electronics extends Product {

    int warrantyMonths;

    public Electronics(Product product, int warrantyMonths) {
        super(product);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double getShippingCost() {
        if (getGrossPrice() > 2000) {
            return 0;
        }

        return  super.getShippingCost();
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " (gwarancja " + warrantyMonths + " mies.)";
    }


//    @Override
//    double getTotalPrice() {
//
//    }
}
