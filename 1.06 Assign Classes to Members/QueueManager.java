public class QueueManager {
    private int currentNumber;        
    private int nowServingNumber;     
    private final QueueLane regularLane;
    private final QueueLane priorityLane;
    private final PriorityValidator validator;
    private final QueueDisplay display;
    private final NotificationService notifier;

    public QueueManager(QueueLane regularLane, QueueLane priorityLane, PriorityValidator validator,
                        QueueDisplay display, NotificationService notifier) {
        if (regularLane == null || priorityLane == null || validator == null
                || display == null || notifier == null) {
            throw new IllegalArgumentException("QueueManager needs all of its parts.");
        }
        if (!regularLane.getLaneType().equals("Regular")
                || !priorityLane.getLaneType().equals("Priority")) {
            throw new IllegalArgumentException("Pass the Regular lane first, then the Priority lane.");
        }
        this.regularLane = regularLane;
        this.priorityLane = priorityLane;
        this.validator = validator;
        this.display = display;
        this.notifier = notifier;
        this.currentNumber = 0;
        this.nowServingNumber = 0;
    }

    public int getCurrentNumber() { return currentNumber; }

    public int getWaitingCount() {
        return regularLane.getWaitingCount() + priorityLane.getWaitingCount();
    }

    
    public QueueTicket assignTicket(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        currentNumber++;
        QueueTicket ticket = new QueueTicket(currentNumber, currentNumber, customer);
        if (validator.validateEligibility(customer)) {
            priorityLane.addTicket(ticket);
        } else {
            regularLane.addTicket(ticket);
        }
        updateQueue();
        return ticket;
    }

    
    public QueueTicket callNextCustomer() {
        QueueTicket ticket = priorityLane.isEmpty() ? regularLane.nextTicket() : priorityLane.nextTicket();
        if (ticket == null) {
            return null;
        }
        ticket.updateStatus("Serving");
        nowServingNumber = ticket.getQueueNumber();
        notifier.sendNotification(ticket.getCustomer(),
                "Your number #" + nowServingNumber + " is now being served.");
        updateQueue();
        return ticket;
    }

    public void updateQueue() {
        display.refreshDisplay(nowServingNumber, getWaitingCount());
        display.displayQueue();
    }
}
