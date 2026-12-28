import java.util.List;

public record LegacyOrder(String id, String customer, int priority, List<String> skus) {

    public LegacyOrder {
        skus = List.copyOf(skus);
    }
}