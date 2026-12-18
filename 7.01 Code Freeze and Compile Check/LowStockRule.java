
/** Defines when a medicine counts as low on stock. */
public interface LowStockRule {
    boolean isLowStock(Medicine medicine);
}
 