import java.util.ArrayList;
import java.util.List;

public class QueueManager {
    private final QueueLane regularLane = new QueueLane("REGULAR");
    private final QueueLane priorityLane = new QueueLane("PRIORITY");
    private final QueueCallingPolicy callingPolicy;
    private int regularCounter = 1;
    private int priorityCounter = 1;
    private QueueTicket currentlyServing;

    public QueueManager(QueueCallingPolicy callingPolicy) {
        if (callingPolicy == null) throw new IllegalArgumentException("Queue calling policy is required.");
        this.callingPolicy = callingPolicy;
    }

    public QueueTicket createTicket(Customer customer, String requestedLane) {
        if (customer == null) throw new IllegalArgumentException("Customer is required.");
        String lane = customer.getQueueLane();
        String requested = Validation.validLane(requestedLane);
        if (!lane.equals(requested)) {
            throw new IllegalArgumentException(
                    "Requested lane must match the customer's eligibility.");
        }

        if (lane.equals("PRIORITY")) {
            PriorityValidator.requirePriorityEligibility(customer);
            String number = String.format("P-%03d", priorityCounter++);
            QueueTicket ticket = new QueueTicket(number, customer, lane);
            priorityLane.addTicket(ticket);
            return ticket;
        }

        String number = String.format("R-%03d", regularCounter++);
        QueueTicket ticket = new QueueTicket(number, customer, lane);
        regularLane.addTicket(ticket);
        return ticket;
    }

    // Priority tickets are called first. Regular tickets are called when no priority ticket is waiting.
    public QueueTicket callNext() {
        QueueTicket next = callingPolicy.selectNext(priorityLane, regularLane);

        if (currentlyServing != null && currentlyServing.getStatus().equals("SERVING")) {
            currentlyServing.setStatus("SERVED");
        }

        if (next != null) {
            next.setStatus("SERVING");
            currentlyServing = next;
        } else {
            currentlyServing = null;
        }
        return next;
    }

    public QueueTicket getCurrentlyServing() {
        return currentlyServing;
    }

    public QueueTicket findTicket(String queueNumber) {
        String target = queueNumber == null ? "" : queueNumber.trim().toUpperCase();
        for (QueueTicket ticket : getAllTickets()) {
            if (ticket.getQueueNumber().equalsIgnoreCase(target)) return ticket;
        }
        return null;
    }

    public List<QueueTicket> getAllTickets() {
        List<QueueTicket> all = new ArrayList<>();
        all.addAll(priorityLane.getTickets());
        all.addAll(regularLane.getTickets());
        return all;
    }

    public List<QueueTicket> getWaitingTickets() {
        List<QueueTicket> waiting = new ArrayList<>();
        for (QueueTicket ticket : getAllTickets()) {
            if (ticket.getStatus().equals("WAITING")) waiting.add(ticket);
        }
        return waiting;
    }

    public int countAhead(QueueTicket target) {
        if (target == null || !target.getStatus().equals("WAITING")) return 0;
        int count = 0;
        for (QueueTicket ticket : getWaitingTickets()) {
            if (ticket == target) break;
            if (target.getLane().equals("PRIORITY")) {
                if (ticket.getLane().equals("PRIORITY")) count++;
            } else {
                count++;
            }
        }
        return count;
    }
}
