import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class OrderProcessor {

    private final List<String> auditLog = new ArrayList<>();

    private int counter;

    public final Supplier<String> generateOrderId = () -> "ORD-" + (++counter);

    public final Consumer<Order> LOG_TO_CONSOLE = order -> System.out.println("Zamówienie " + order.id());

    public final Consumer<Order> ADD_TO_AUDIT = order -> auditLog.add("Przetworzono " + order.id());

    public final Consumer<Order> SEND_CONFIRMATION = order -> System.out.println("E-mail do " + order.customer().email() + " | Potwierdzenie zamówienia " + order.id());

    public Consumer<Order> buildPipeline(boolean withAudit, boolean withEmail) {
        Consumer<Order> pipeline = LOG_TO_CONSOLE;

        if (withAudit) {
            pipeline = pipeline.andThen(ADD_TO_AUDIT);
        }

        if (withEmail) {
            pipeline = pipeline.andThen(SEND_CONFIRMATION);
        }

        return pipeline;
    }

    public Order createOrder(Customer c, List<Product> items, Supplier<String> idGenerator) {
        return new Order(idGenerator.get(), c, items);
    }

    public List<String> getAuditLog() {
        return List.copyOf(auditLog);
    }
}