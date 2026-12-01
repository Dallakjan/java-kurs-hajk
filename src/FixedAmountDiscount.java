public class FixedAmountDiscount implements DiscountPolicy {
    private final double amount;

    public FixedAmountDiscount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Kwota rabatu nie może być ujemna");
        }
        this.amount = amount;
    }

    @Override
    public double apply(double price) {
        return Math.max(0.01, price - amount);
    }

    @Override
    public String getName() {
        return String.format("Rabat kwotowy %.2f zł", amount);
    }
}
