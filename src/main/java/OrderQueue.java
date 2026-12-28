import java.util.*;

public class OrderQueue {

    private final PriorityQueue<LegacyOrder> pending = new PriorityQueue<>(
            Comparator.comparingInt(LegacyOrder::priority)
                    .reversed()
                    .thenComparing(LegacyOrder::id)
    );

    private final Deque<LegacyOrder> completed = new ArrayDeque<>();
    private final Map<String, Status> statuses = new LinkedHashMap<>();

    public void submit(LegacyOrder o) {
        if (statuses.putIfAbsent(o.id(), Status.NOWE) != null) {
            throw new IllegalArgumentException(
                    "Powtórzone ID: " + o.id()
            );
        }

        pending.add(o);
    }

    public Optional<LegacyOrder> processNext() {
        LegacyOrder o = pending.poll();

        if (o == null) {
            return Optional.empty();
        }

        statuses.put(o.id(), Status.ZREALIZOWANE);
        completed.addFirst(o);

        if (completed.size() > 10) {
            completed.pollLast();
        }

        return Optional.of(o);
    }

    public Optional<LegacyOrder> peekNext() {
        return Optional.ofNullable(pending.peek());
    }

    public Optional<LegacyOrder> undoLast() {
        LegacyOrder o = completed.pollFirst();

        if (o == null) {
            return Optional.empty();
        }

        pending.add(o);
        statuses.put(o.id(), Status.NOWE);

        return Optional.of(o);
    }

    public List<LegacyOrder> getHistory() {
        return List.copyOf(completed);
    }

    public Map<Status, List<String>> groupByStatus() {
        Map<Status, List<String>> groups = new EnumMap<>(Status.class);

        statuses.forEach((id, status) ->
                groups.computeIfAbsent(status, key -> new ArrayList<>())
                        .add(id)
        );

        return groups;
    }

    public Set<String> findCustomersWithPendingOrders() {
        Set<String> customers = new TreeSet<>();

        for (LegacyOrder o : pending) {
            customers.add(o.customer());
        }

        return customers;
    }

    public List<LegacyOrder> getPendingOrders() {
        return List.copyOf(pending);
    }
}