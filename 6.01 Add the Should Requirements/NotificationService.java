public class NotificationService implements Notifier {
    @Override
    public void queueCreated(QueueTicket ticket) {
        System.out.println("Notification: Your queue number is " + ticket.getQueueNumber()
                + ". Please wait for your number to be called.");
    }

    @Override
    public void queueStatus(QueueTicket ticket, int peopleAhead) {
        if (ticket == null) {
            System.out.println("Queue number not found.");
            return;
        }
        System.out.println("Queue number: " + ticket.getQueueNumber());
        System.out.println("Status: " + ticket.getStatus());
        switch (ticket.getStatus()) {
            case "WAITING" -> System.out.println("Approximate customers ahead in the applicable queue: " + peopleAhead);
            case "SERVING" -> System.out.println("It is your turn. Please proceed to the counter.");
            default -> System.out.println("Your transaction has been marked as served.");
        }
    }

    @Override
    public void lowStock(Medicine medicine) {
        System.out.println("LOW STOCK ALERT: " + medicine.getName()
                + " has only " + medicine.getQuantity() + " left.");
    }

    @Override
    public void expiring(Medicine medicine) {
        System.out.println("EXPIRATION ALERT: " + medicine.getName()
                + " expires on " + medicine.getExpirationDate() + ".");
    }

    @Override
    public void turnApproaching(QueueTicket ticket, int peopleAhead) {
        System.out.println("Your turn is approaching: queue " + ticket.getQueueNumber()
                + ". Customers ahead: " + peopleAhead + ". Please stay nearby.");
    }
}
