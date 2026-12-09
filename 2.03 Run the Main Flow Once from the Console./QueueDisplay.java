public class QueueDisplay {
    public static void showCurrent(QueueManager manager) {
        QueueTicket current = manager.getCurrentlyServing();
        System.out.println("\n===== CURRENT QUEUE =====");
        if (current == null) System.out.println("No customer is currently being served.");
        else System.out.println("Now serving: " + current.getQueueNumber()
                + " (" + current.getLane() + ") - " + current.getCustomer().getName());
    }

    public static void showAll(QueueManager manager) {
        System.out.println("\n===== QUEUE LIST =====");
        if (manager.getAllTickets().isEmpty()) {
            System.out.println("No queue records yet.");
            return;
        }
        for (QueueTicket ticket : manager.getAllTickets()) System.out.println(ticket);
    }
}
