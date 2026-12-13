import java.util.ArrayList;
import java.util.List;

public class QueueLane extends NamedEntity {
    private final List<QueueTicket> tickets = new ArrayList<>();

    public QueueLane(String name) {
        super(Validation.validLane(name), "Lane name");
    }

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

