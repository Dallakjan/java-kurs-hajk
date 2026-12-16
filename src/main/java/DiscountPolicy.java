
public interface DiscountPolicy {

    Money apply(Money price);

    String getName();

    default boolean appliesTo(LegacyProduct p) {
        return true;
    }
}
