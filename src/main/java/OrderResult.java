import java.util.List;

public record OrderResult(
        List<Product> accepted,
        List<String> rejected
) {
    public OrderResult {
        accepted = List.copyOf(accepted);
        rejected = List.copyOf(rejected);
    }
}