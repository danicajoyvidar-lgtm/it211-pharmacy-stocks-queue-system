/** Low stock when quantity is at or below the medicine's own minimum quantity. */
public final class MinimumQuantityLowStockRule implements LowStockRule {
    @Override
    public boolean isLowStock(Medicine medicine) {
        return medicine.getQuantity() <= medicine.getMinimumQuantity();
    }
}
