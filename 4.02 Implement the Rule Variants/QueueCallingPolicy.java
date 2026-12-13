/** Defines the rule used to choose the next waiting queue ticket. */
public interface QueueCallingPolicy {
    QueueTicket selectNext(QueueLane priorityLane, QueueLane regularLane);
}
