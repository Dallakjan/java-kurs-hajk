import java.util.concurrent.ThreadLocalRandom;

public class PaymentService {

    public boolean charge(Order order) {
        simulateDelay();

        if (ThreadLocalRandom.current().nextInt(5) == 0) {
            throw new RuntimeException("Payment failed");
        }

        return true;
    }

    private void simulateDelay() {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(100, 501));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}