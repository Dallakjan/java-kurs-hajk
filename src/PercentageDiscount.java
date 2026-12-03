public class PercentageDiscount implements DiscountPolicy {

    private final int percentage;

    public PercentageDiscount(int percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException(
                    "Procent rabatu musi być od 0 do 100"
            );
        }

        this.percentage = percentage;
    }

    @Override
    public Money apply(Money price) {
        return price.subtract(price.applyPercent(percentage));
    }

    @Override
    public String getName() {
        return String.format("Rabat %d%%", percentage);
    }
}