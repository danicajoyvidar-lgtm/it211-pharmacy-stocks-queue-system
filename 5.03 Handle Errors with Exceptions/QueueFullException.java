/** Raised when a new ticket would exceed the configured active queue capacity. */
public final class QueueFullException extends IllegalStateException {
    public QueueFullException(int capacity) {
        super("The queue is full (capacity " + capacity + "). Please try again later.");
    }
}
