import java.time.LocalDate;


public class QueueTicket {
    private final int ticketId;
    private final int queueNumber;
    private String status; // Waiting, Serving, Done, or Cancelled
    private final LocalDate dateIssued;
    private final Customer customer;

    public QueueTicket(int ticketId, int queueNumber, Customer customer) {
        if (ticketId <= 0 || queueNumber <= 0) {
            throw new IllegalArgumentException("Ticket ID and queue number must be positive.");
        }
        if (customer == null) {
            throw new IllegalArgumentException("A ticket needs a customer.");
        }
        this.ticketId = ticketId;
        this.queueNumber = queueNumber;
        this.customer = customer;
        this.status = "Waiting";
        this.dateIssued = LocalDate.now();
    }

    public int getTicketId() { return ticketId; }
    public int getQueueNumber() { return queueNumber; }
    public String getStatus() { return status; }
    public LocalDate getDateIssued() { return dateIssued; }
    public Customer getCustomer() { return customer; }

    
    public int generateNumber() {
        return queueNumber;
    }

    public void updateStatus(String status) {
        if (status == null) {
            throw new IllegalArgumentException("Status is required.");
        }
        String s = status.trim();
        if (s.equalsIgnoreCase("Waiting")) this.status = "Waiting";
        else if (s.equalsIgnoreCase("Serving")) this.status = "Serving";
        else if (s.equalsIgnoreCase("Done")) this.status = "Done";
        else if (s.equalsIgnoreCase("Cancelled")) this.status = "Cancelled";
        else throw new IllegalArgumentException(
                "Status must be Waiting, Serving, Done, or Cancelled.");
    }
}
