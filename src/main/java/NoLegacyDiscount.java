public class NoLegacyDiscount implements LegacyDiscountPolicy {

    @Override
    public Money apply(Money price) {
        return price;
    }

    @Override
    public String getName() {
        return "Brak rabatu";
    }
}