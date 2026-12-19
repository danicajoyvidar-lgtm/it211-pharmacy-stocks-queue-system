/** Calls regular customers first, then priority customers. */
public final class RegularFirstQueueCallingPolicy implements QueueCallingPolicy {
    @Override
    public QueueTicket selectNext(QueueLane priorityLane, QueueLane regularLane) {
        QueueTicket next = regularLane.getNextWaiting();
        return next != null ? next : priorityLane.getNextWaiting();
    }
}