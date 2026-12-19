/** Alerts only when a medicine has no units left. */
public final class OutOfStockLowStockRule implements LowStockRule {
    @Override
    public boolean isLowStock(Medicine medicine) {
        return medicine.getQuantity() == 0;
    }
}