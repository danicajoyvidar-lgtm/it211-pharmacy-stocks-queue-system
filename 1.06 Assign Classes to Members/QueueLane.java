import java.util.LinkedList;
import java.util.Queue;


public class QueueLane {
    private final int laneId;
    private final String laneType; // Regular or Priority
    private final Queue<QueueTicket> tickets = new LinkedList<>();

    public QueueLane(int laneId, String laneType) {
        if (laneId <= 0) {
            throw new IllegalArgumentException("Lane ID must be a positive number.");
        }
        if (laneType == null
                || !(laneType.equalsIgnoreCase("Regular") || laneType.equalsIgnoreCase("Priority"))) {
            throw new IllegalArgumentException("Lane type must be Regular or Priority.");
        }
        this.laneId = laneId;
        this.laneType = laneType.equalsIgnoreCase("Priority") ? "Priority" : "Regular";
    }

    public int getLaneId() { return laneId; }
    public String getLaneType() { return laneType; }
    public int getWaitingCount() { return tickets.size(); }
    public boolean isEmpty() { return tickets.isEmpty(); }

    public void addTicket(QueueTicket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null.");
        }
        tickets.add(ticket);
    }

    
    public QueueTicket nextTicket() {
        return tickets.poll();
    }
}

