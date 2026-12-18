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

    public static void showPublicBoard(QueueManager queueManager) {
        System.out.println("\n===== PHARMACY QUEUE DISPLAY =====");
        QueueTicket current = queueManager.getCurrentlyServing();
        System.out.println("Now serving: " + (current == null ? "--" : current.getQueueNumber()));
        System.out.println("Waiting queue numbers:");
        boolean found = false;
        for (QueueTicket ticket : queueManager.getAllTickets()) {
            if (ticket.getStatus().equals("WAITING")) {
                System.out.println("- " + ticket.getQueueNumber() + " (" + ticket.getLane() + ")");
                found = true;
            }
        }
        if (!found) System.out.println("No customers waiting.");
    }
}
