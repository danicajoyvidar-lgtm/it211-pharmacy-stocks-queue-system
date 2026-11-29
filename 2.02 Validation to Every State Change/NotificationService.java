public class NotificationService {
    private String message;

    public NotificationService() {
        this.message = "";
    }

    public String getMessage() { return message; }

    public void sendNotification(Customer customer, String message) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }
        this.message = message.trim();
        System.out.println("[Notify " + customer.getName() + " - "
                + customer.getContactNumber() + "] " + this.message);
    }

    public void sendQueueUpdate(int nowServing, int waiting) {
        if (nowServing < 0 || waiting < 0) {
            throw new IllegalArgumentException("Queue numbers cannot be negative.");
        }
        this.message = "Now serving #" + nowServing + ". Waiting: " + waiting;
        System.out.println("[Queue update] " + this.message);
    }

    public void sendStaffAlert(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }
        this.message = message.trim();
        System.out.println("[Staff alert] " + this.message);
    }
}
