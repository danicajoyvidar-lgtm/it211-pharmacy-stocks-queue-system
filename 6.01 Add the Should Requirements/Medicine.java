import java.time.LocalDate;

public final class Medicine extends NamedEntity {
    private final String id;
    private final String category;
    private int quantity;
    private int minimumQuantity;
    private LocalDate expirationDate;

    public Medicine(String id, String name, int quantity,
                    int minimumQuantity, LocalDate expirationDate) {
        this(id, name, "General", quantity, minimumQuantity, expirationDate);
    }

    public Medicine(String id, String name, String category, int quantity,
                    int minimumQuantity, LocalDate expirationDate) {
        super(name, "Medicine name");
        this.id = Validation.requireText(id, "Medicine ID");
        this.category = Validation.requireText(category, "Medicine category");
        setQuantity(quantity);
        setMinimumQuantity(minimumQuantity);
        setExpirationDate(expirationDate);
    }

    public String getId() { return id; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public int getMinimumQuantity() { return minimumQuantity; }
    public LocalDate getExpirationDate() { return expirationDate; }

    public void setName(String name) {
        setName(name, "Medicine name");
    }

    public void setQuantity(int quantity) {
        this.quantity = Validation.nonNegativeInt(quantity, "Quantity");
    }

    public void setMinimumQuantity(int minimumQuantity) {
        this.minimumQuantity = Validation.nonNegativeInt(minimumQuantity, "Minimum quantity");
    }

    public void setExpirationDate(LocalDate expirationDate) {
        this.expirationDate = Validation.validDate(expirationDate, "Expiration date");
    }

    public boolean isAvailable() {
        return quantity > 0 && !expirationDate.isBefore(LocalDate.now());
    }

    public boolean isLowStock() {
        return quantity <= minimumQuantity;
    }

    @Override
    public String toString() {
        return id + " | " + getName() + " | Category: " + category + " | Quantity: " + quantity
                + " | Minimum: " + minimumQuantity
                + " | Expires: " + expirationDate
                + " | " + (isAvailable() ? "AVAILABLE" : "NOT AVAILABLE");
    }
}
