import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryManager {
    private final int inventoryId;
    private final List<Medicine> medicines = new ArrayList<>();

    public InventoryManager(int inventoryId) {
        if (inventoryId <= 0) {
            throw new IllegalArgumentException("Inventory ID must be a positive number.");
        }
        this.inventoryId = inventoryId;
    }

    public int getInventoryId() { return inventoryId; }

    public List<Medicine> getMedicines() {
        return Collections.unmodifiableList(medicines);
    }

    public void addMedicine(Medicine m) {
        if (m == null) {
            throw new IllegalArgumentException("Medicine cannot be null.");
        }
        if (findById(m.getMedicineId()) != null) {
            throw new IllegalArgumentException("Medicine ID " + m.getMedicineId() + " already exists.");
        }
        medicines.add(m);
    }


    public void updateStock(int medicineId, int quantity) {
        Medicine m = findById(medicineId);
        if (m == null) {
            throw new IllegalArgumentException("Medicine ID " + medicineId + " not found.");
        }
        m.setQuantity(quantity);
    }

    public void removeMedicine(int medicineId) {
        Medicine m = findById(medicineId);
        if (m == null) {
            throw new IllegalArgumentException("Medicine ID " + medicineId + " not found.");
        }
        medicines.remove(m);
    }

    public Medicine findById(int medicineId) {
        for (Medicine m : medicines) {
            if (m.getMedicineId() == medicineId) {
                return m;
            }
        }
        return null;
    }

    public void viewInventory() {
        System.out.println("=== Inventory #" + inventoryId + " ===");
        if (medicines.isEmpty()) {
            System.out.println("(no medicines yet)");
        }
        for (Medicine m : medicines) {
            System.out.println(m);
        }
    }

    
    public List<StockAlert> generateStockAlerts() {
        List<StockAlert> alerts = new ArrayList<>();
        int id = 1;
        for (Medicine m : medicines) {
            if (m.isLowStock()) {
                StockAlert alert = new StockAlert(id++);
                alert.checkMinimumStock(m);
                alerts.add(alert);
            }
        }
        return alerts;
    }
}

