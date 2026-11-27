public class PercentageDiscount implements DiscountPolicy {
    private final double percentage;

    public PercentageDiscount(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Procent rabatu musi być od 0 do 100");
        }
        this.percentage = percentage;
    }

    @Override
    public double apply(double price) {
        return price * (1 - percentage / 100);
    }

    @Override
    public String getName() {
        return String.format("Rabat %.0f%%", percentage);
    }
}
