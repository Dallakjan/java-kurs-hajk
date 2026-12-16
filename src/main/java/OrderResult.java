import java.util.List;

public record OrderResult(
        List<LegacyProduct> accepted,
        List<String> rejected
) {
    public OrderResult {
        accepted = List.copyOf(accepted);
        rejected = List.copyOf(rejected);
    }
}