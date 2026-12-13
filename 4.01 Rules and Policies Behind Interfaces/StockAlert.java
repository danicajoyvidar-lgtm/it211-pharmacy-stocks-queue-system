public class StockAlert {
    public static void showLowStock(InventoryManager inventory, LowStockRule rule, Notifier notifier) {
        boolean found = false;
        for (Medicine medicine : inventory.getMedicines()) {
            if (rule.isLowStock(medicine)) {
                notifier.lowStock(medicine);
                found = true;
            }
        }
        if (!found) System.out.println("No low-stock medicines.");
    }
}