import java.util.List;

/**
 * Staff-facing summary of the main records (queue, inventory, usage).
 * Read-only: it only asks PharmacyApplication and never changes any record.
 */
public final class StaffDashboard {
    private StaffDashboard() {}

    public static void show(PharmacyApplication app) {
        System.out.println("\n========== STAFF STATUS VIEW ==========");
        showQueueStatus(app);
        showInventoryStatus(app);
    }

    private static void showQueueStatus(PharmacyApplication app) {
        int waitingPriority = 0, waitingRegular = 0, served = 0;
        for (QueueTicket ticket : app.allTickets()) {
            switch (ticket.getStatus()) {
                case "WAITING" -> {
                    if (app.isPriorityLane(ticket)) waitingPriority++;
                    else waitingRegular++;
                }
                case "SERVED" -> served++;
                default -> { } // SERVING is shown under "Now serving"
            }
        }
        QueueTicket serving = app.currentlyServing();

        System.out.println("\n----- QUEUE STATUS -----");
        System.out.println("Now serving       : " + (serving == null ? "None"
                : serving.getQueueNumber() + " (" + serving.getLane() + ") - "
                  + serving.getCustomer().getName()));
        System.out.println("Waiting (Priority): " + waitingPriority);
        System.out.println("Waiting (Regular) : " + waitingRegular);
        System.out.println("Served            : " + served);
        System.out.println("Queue usage       : " + app.activeTicketCount()
                + " / " + app.queueCapacity());
    }

    private static void showInventoryStatus(PharmacyApplication app) {
        List<Medicine> medicines = app.medicines();
        int available = 0;
        for (Medicine medicine : medicines) {
            if (app.isMedicineAvailable(medicine)) available++;
        }

        System.out.println("\n----- INVENTORY STATUS -----");
        System.out.println("Medicines recorded: " + medicines.size());
        System.out.println("Available         : " + available);
        System.out.println("Low stock         : " + app.lowStockMedicines().size());
        System.out.println("Expiry alerts     : " + app.expiringMedicines().size()
                + " (" + app.expiryRuleDescription() + ")");

        if (medicines.isEmpty()) return;
        System.out.println("\nID   | Name | Qty | Status");
        for (Medicine medicine : medicines) {
            StringBuilder flags = new StringBuilder();
            if (app.isLowStock(medicine)) flags.append("[LOW STOCK] ");
            if (app.shouldAlertExpiry(medicine)) flags.append("[EXPIRY] ");
            if (!app.isMedicineAvailable(medicine)) flags.append("[UNAVAILABLE] ");
            String status = flags.length() == 0 ? "OK" : flags.toString().trim();
            System.out.println(medicine.getId() + " | " + medicine.getName()
                    + " | " + medicine.getQuantity() + " | " + status);
        }
    }
}