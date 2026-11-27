public class ElectronicsOnlyDiscount implements DiscountPolicy {
    @Override
    public double apply(double price) {
        return price * 0.90;
    }

    @Override
    public String getName() {
        return "Rabat 10% na elektronikę";
    }

    @Override
    public boolean appliesTo(Product product) {
        return product instanceof Electronics;
    }
}
