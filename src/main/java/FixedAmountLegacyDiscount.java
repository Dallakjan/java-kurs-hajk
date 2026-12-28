public class FixedAmountLegacyDiscount implements LegacyDiscountPolicy {

    private final Money amount;

    public FixedAmountLegacyDiscount(Money amount) {
        if (amount == null) {
            throw new ShopException("Kwota rabatu nie może być null");
        }

        this.amount = amount;
    }

    @Override
    public Money apply(Money price) {
        Money minPrice = Money.of("0.01", price.currency());

        if (!price.currency().equals(amount.currency())) {
            throw new ShopException("Waluty się nie zgadzają");
        }

        if (!price.isGreaterThan(amount)) {
            return minPrice;
        }

        return price.subtract(amount);
    }

    @Override
    public String getName() {
        return String.format("Rabat kwotowy %s", amount);
    }
}