import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class ExpirationMonitor {

    
    public boolean checkExpirationDate(Medicine medicine, int daysAhead) {
        if (medicine == null) {
            throw new IllegalArgumentException("Medicine cannot be null.");
        }
        if (daysAhead < 0) {
            throw new IllegalArgumentException("Days ahead cannot be negative.");
        }
        LocalDate limit = LocalDate.now().plusDays(daysAhead);
        return !medicine.getExpirationDate().isAfter(limit);
    }

    
    public List<Medicine> identifyExpiredMedicine(InventoryManager inventory) {
        if (inventory == null) {
            throw new IllegalArgumentException("InventoryManager cannot be null.");
        }
        List<Medicine> expired = new ArrayList<>();
        for (Medicine m : inventory.getMedicines()) {
            if (m.isExpired()) {
                expired.add(m);
            }
        }
        return expired;
    }
}
