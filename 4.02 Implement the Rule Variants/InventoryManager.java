import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    private final List<Medicine> medicines = new ArrayList<>();

    public void addMedicine(Medicine medicine) {
        if (medicine == null) throw new IllegalArgumentException("Medicine is required.");
        if (findById(medicine.getId()) != null) {
            throw new IllegalArgumentException("A medicine with that ID already exists.");
        }
        medicines.add(medicine);
    }

    public Medicine findById(String id) {
        for (Medicine medicine : medicines) {
            if (medicine.getId().equalsIgnoreCase(id.trim())) return medicine;
        }
        return null;
    }

    public Medicine findByName(String name) {
        for (Medicine medicine : medicines) {
            if (medicine.getName().equalsIgnoreCase(name.trim())) return medicine;
        }
        return null;
    }

    public boolean updateQuantity(String id, int quantity) {
        Medicine medicine = findById(id);
        if (medicine == null) return false;
        medicine.setQuantity(quantity);
        return true;
    }

    public List<Medicine> getMedicines() {
        return new ArrayList<>(medicines);
    }

    public List<Medicine> getLowStockMedicines() {
        List<Medicine> result = new ArrayList<>();
        for (Medicine medicine : medicines) if (medicine.isLowStock()) result.add(medicine);
        return result;
    }
}
