public class ElectronicsOnlyLegacyDiscount implements LegacyDiscountPolicy {

    @Override
    public Money apply(Money price) {
        return price.subtract(price.applyPercent(10));
    }

    @Override
    public String getName() {
        return "Rabat 10% na elektronikę";
    }

    @Override
    public boolean appliesTo(LegacyProduct p) {
        return p instanceof Electronics;
    }
}