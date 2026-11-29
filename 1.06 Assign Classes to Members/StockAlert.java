public class StockAlert {
    private final int alertId;
    private String alertMessage;

    public StockAlert(int alertId) {
        if (alertId <= 0) {
            throw new IllegalArgumentException("Alert ID must be a positive number.");
        }
        this.alertId = alertId;
        this.alertMessage = "";
    }

    public int getAlertId() { return alertId; }
    public String getAlertMessage() { return alertMessage; }

    
    public void checkMinimumStock(Medicine medicine) {
        if (medicine == null) {
            throw new IllegalArgumentException("Medicine cannot be null.");
        }
        if (medicine.isLowStock()) {
            alertMessage = "LOW STOCK: " + medicine.getMedicineName()
                    + " (" + medicine.getQuantity() + " left, minimum is "
                    + medicine.getMinimumStock() + ")";
        } else {
            alertMessage = "";
        }
    }

    public void sendStockAlert(NotificationService notifier) {
        if (notifier == null) {
            throw new IllegalArgumentException("NotificationService cannot be null.");
        }
        if (!alertMessage.isEmpty()) {
            notifier.sendStaffAlert(alertMessage);
        }
    }
}
