public interface DiscountPolicy {
    double apply(double price);

    String getName();

    default boolean appliesTo(Product product) {
        return true;
    }
}
