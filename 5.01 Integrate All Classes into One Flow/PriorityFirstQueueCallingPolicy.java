/** Calls priority customers first, then regular customers. */
public final class PriorityFirstQueueCallingPolicy implements QueueCallingPolicy {
    @Override
    public QueueTicket selectNext(QueueLane priorityLane, QueueLane regularLane) {
        QueueTicket next = priorityLane.getNextWaiting();
        return next != null ? next : regularLane.getNextWaiting();
    }
}
