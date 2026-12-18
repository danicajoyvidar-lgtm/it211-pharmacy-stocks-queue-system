/** Defines how the system sends messages (console, SMS, on-screen, etc.). */
public interface Notifier {
    void queueCreated(QueueTicket ticket);
    void queueStatus(QueueTicket ticket, int peopleAhead);
    void lowStock(Medicine medicine);
    void expiring(Medicine medicine);
    void turnApproaching(QueueTicket ticket, int peopleAhead);
}
