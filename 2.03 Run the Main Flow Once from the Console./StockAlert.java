public class StockAlert {
    public static void showLowStock(InventoryManager inventory) {
        boolean found = false;
        for (Medicine medicine : inventory.getLowStockMedicines()) {
            NotificationService.lowStock(medicine);
            found = true;
        }
        if (!found) System.out.println("No low-stock medicines.");
    }
}
