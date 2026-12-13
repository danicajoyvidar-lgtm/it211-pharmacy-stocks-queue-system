public class ExpirationMonitor {
    public static void showExpiring(InventoryManager inventory, ExpiryAlertRule rule, Notifier notifier) {
        boolean found = false;
        for (Medicine medicine : inventory.getMedicines()) {
            if (rule.shouldAlert(medicine)) {
                notifier.expiring(medicine);
                found = true;
            }
        }
        if (!found) System.out.println("No medicines expiring " + rule.describe() + ".");
    }
}
