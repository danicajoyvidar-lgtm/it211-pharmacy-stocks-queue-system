/** Alerts when stock is at or below a configured quantity. */
public final class FixedThresholdLowStockRule implements LowStockRule {
    private final int threshold;

    public FixedThresholdLowStockRule(int threshold) {
        this.threshold = Validation.nonNegativeInt(threshold, "Low-stock threshold");
    }

    @Override
    public boolean isLowStock(Medicine medicine) {
        return medicine.getQuantity() <= threshold;
    }
}