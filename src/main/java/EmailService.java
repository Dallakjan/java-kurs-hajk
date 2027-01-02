import java.util.concurrent.ThreadLocalRandom;

public class EmailService {

    public void sendConfirmation(Order order) {
        simulateDelay();

        if (ThreadLocalRandom.current().nextInt(5) == 0) {
            throw new RuntimeException("Email sending failed");
        }

        System.out.println("Email sent to " + order.customer());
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