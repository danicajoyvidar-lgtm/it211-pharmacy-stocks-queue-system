import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QueueTicket {
    private final String queueNumber;
    private final Customer customer;
    private final String lane;
    private final LocalDateTime createdAt;
    private String status;

    public QueueTicket(String queueNumber, Customer customer, String lane) {
        this.queueNumber = Validation.requireText(queueNumber, "Queue number");
        if (customer == null) throw new IllegalArgumentException("Customer is required.");
        this.customer = customer;
        this.lane = Validation.validLane(lane);
        this.createdAt = LocalDateTime.now();
        this.status = "WAITING";
    }

    public String getQueueNumber() { return queueNumber; }
    public Customer getCustomer() { return customer; }
    public String getLane() { return lane; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = Validation.validStatus(status);
    }

    @Override
    public String toString() {
        return queueNumber + " | " + lane + " | " + customer.getName()
                + " | " + status + " | "
                + createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }
}
