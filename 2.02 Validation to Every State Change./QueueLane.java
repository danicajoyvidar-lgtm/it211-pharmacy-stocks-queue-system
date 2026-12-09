import java.util.ArrayList;
import java.util.List;

public class QueueLane {
    private final String name;
    private final List<QueueTicket> tickets = new ArrayList<>();

    public QueueLane(String name) {
        this.name = Validation.validLane(name);
    }

    public String getName() { return name; }

    public void addTicket(QueueTicket ticket) {
        if (ticket == null) throw new IllegalArgumentException("Ticket is required.");
        tickets.add(ticket);
    }

    public List<QueueTicket> getTickets() {
        return new ArrayList<>(tickets);
    }

    public QueueTicket getNextWaiting() {
        for (QueueTicket ticket : tickets) {
            if (ticket.getStatus().equals("WAITING")) return ticket;
        }
        return null;
    }
}
