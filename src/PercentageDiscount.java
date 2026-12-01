public class PercentageDiscount implements DiscountPolicy {
    private final int percentage;

    public PercentageDiscount(int percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Procent rabatu musi być od 0 do 100");
        }
        this.percentage = percentage;
    }

    @Override
    public double apply(double price) {
        return price - (price * percentage / 100);
    }

    @Override
    public String getName() {
        return String.format("Rabat %d%%", percentage);
    }
}
