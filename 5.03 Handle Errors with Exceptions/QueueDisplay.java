public class QueueDisplay {
    public static void showCurrent(QueueManager queueManager) {
        QueueTicket current = queueManager.getCurrentlyServing();
        System.out.println("\n===== CURRENT QUEUE =====");
        if (current == null) {
            System.out.println("No customer is currently being served.");
        } else {
            System.out.println("Now serving: " + current.getQueueNumber()
                    + " (" + current.getLane() + ") - " + current.getCustomer().getName());
        }
    }

    public static void showAll(QueueManager queueManager) {
        System.out.println("\n===== QUEUE LIST =====");
        if (queueManager.getAllTickets().isEmpty()) {
            System.out.println("No queue records yet.");
            return;
        }
        for (QueueTicket ticket : queueManager.getAllTickets()) {
            System.out.println(ticket);
        }
    }
}
