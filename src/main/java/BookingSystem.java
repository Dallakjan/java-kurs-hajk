import java.util.HashMap;
import java.util.Map;

public class BookingSystem {

    private final Map<Integer, Seat> seats = new HashMap<>();

    public BookingSystem() {
        for (int i = 1; i <= 20; i++) {
            seats.put(i, new Seat(i, null));
        }
    }

    public synchronized boolean reserve(int seatNumber, String customer) {
        Seat seat = seats.get(seatNumber);

        if (seat == null || seat.reservedBy() != null) {
            return false;
        }

        seats.put(seatNumber, new Seat(seatNumber, customer));
        return true;
    }

    public synchronized int availableCount() {
        int count = 0;

        for (Seat seat : seats.values()) {
            if (seat.reservedBy() == null) {
                count++;
            }
        }

        return count;
    }

    public synchronized Map<Integer, String> reservations() {
        Map<Integer, String> result = new HashMap<>();

        for (Seat seat : seats.values()) {
            if (seat.reservedBy() != null) {
                result.put(seat.number(), seat.reservedBy());
            }
        }

        return result;
    }

    public synchronized boolean reserveAdjacent(
            int first,
            int count,
            String customer
    ) {
        for (int i = first; i < first + count; i++) {
            Seat seat = seats.get(i);

            if (seat == null || seat.reservedBy() != null) {
                return false;
            }
        }

        for (int i = first; i < first + count; i++) {
            seats.put(i, new Seat(i, customer));
        }

        return true;
    }
}