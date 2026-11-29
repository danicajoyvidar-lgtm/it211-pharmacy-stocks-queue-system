import java.time.LocalDate;

public class Medicine {
    private final int medicineId;
    private String medicineName;
    private int quantity;
    private LocalDate expirationDate;
    private int minimumStock;

    public Medicine(int medicineId, String medicineName, int quantity,
                    LocalDate expirationDate, int minimumStock) {
        if (medicineId <= 0) {
            throw new IllegalArgumentException("Medicine ID must be a positive number.");
        }
        this.medicineId = medicineId;
        this.medicineName = medicineName.trim();
        this.quantity = quantity;
        this.expirationDate = expirationDate;
        this.minimumStock = minimumStock;
    }

    
    public int getMedicineId() { return medicineId; }
    public String getMedicineName() { return medicineName; }
    public int getQuantity() { return quantity; }
    public LocalDate getExpirationDate() { return expirationDate; }
    public int getMinimumStock() { return minimumStock; }

    
    public void setMedicineName(String medicineName) {
        if (medicineName == null || medicineName.trim().isEmpty()) {
            throw new IllegalArgumentException("Medicine name cannot be empty.");
        }
        this.medicineName = medicineName.trim();
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    public void setExpirationDate(LocalDate expirationDate) {
        if (expirationDate == null) {
            throw new IllegalArgumentException("Expiration date is required.");
        }
        this.expirationDate = expirationDate;
    }

    public void setMinimumStock(int minimumStock) {
        if (minimumStock < 0) {
            throw new IllegalArgumentException("Minimum stock cannot be negative.");
        }
        this.minimumStock = minimumStock;
    }

    
    public boolean isExpired() {
        return expirationDate.isBefore(LocalDate.now());
    }

    public boolean isAvailable() {
        return quantity > 0 && !isExpired();
    }

    public boolean isLowStock() {
        return quantity <= minimumStock;
    }

    @Override
    public String toString() {
        return medicineId + " | " + medicineName + " | qty: " + quantity
                + " | expires: " + expirationDate + " | min: " + minimumStock;
    }
}

