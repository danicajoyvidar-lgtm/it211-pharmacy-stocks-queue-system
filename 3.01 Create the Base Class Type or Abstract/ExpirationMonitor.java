import java.time.LocalDate;

public class ExpirationMonitor {
    public static void showExpiring(InventoryManager inventory, int days) {
        LocalDate limit = LocalDate.now().plusDays(days);
        boolean found = false;
        for (Medicine medicine : inventory.getMedicines()) {
            if (!medicine.getExpirationDate().isBefore(LocalDate.now())
                    && !medicine.getExpirationDate().isAfter(limit)) {
                NotificationService.expiring(medicine);
                found = true;
            }
        }
        if (!found) System.out.println("No medicines expiring within the next " + days + " days.");
    }
}
