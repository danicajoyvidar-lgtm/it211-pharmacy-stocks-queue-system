public class MedicineSearch {
    public static void search(InventoryManager inventory, String name) {
        Medicine medicine = inventory.findByName(name);
        if (medicine == null) {
            System.out.println("Medicine not found in the pharmacy inventory.");
        } else {
            System.out.println("Medicine: " + medicine.getName());
            System.out.println("Availability: " + (medicine.isAvailable() ? "AVAILABLE" : "NOT AVAILABLE"));
            if (medicine.isAvailable()) {
                System.out.println("Quantity available: " + medicine.getQuantity());
            }
        }
    }
}

