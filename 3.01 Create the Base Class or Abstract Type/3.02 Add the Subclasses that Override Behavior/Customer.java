public abstract class Customer extends Person {
    private String contactNumber;

    protected Customer(int customerId, String name, String contactNumber) {
        super(customerId, name); // ID and name validation live in Person
        setContactNumber(contactNumber);
    }

    // Kept so existing code that calls getCustomerId() still compiles
    public int getCustomerId() { return getId(); }

    public String getContactNumber() { return contactNumber; }

    @Override
    public String getRole() { return "Customer"; }

    /** Name of this customer's category (each subclass overrides). */
    public abstract String getCategory();

    /** True if this customer goes to the Priority lane (each subclass overrides). */
    public abstract boolean isPriority();

    /** Discount as a fraction, e.g. 0.20 = 20% (each subclass overrides). */
    public abstract double getDiscountRate();

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || !contactNumber.matches("\\d{7,11}")) {
            throw new IllegalArgumentException("Contact number must be 7 to 11 digits.");
        }
        this.contactNumber = contactNumber;
    }

    public QueueTicket requestQueueNumber(QueueManager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("QueueManager cannot be null.");
        }
        return manager.assignTicket(this);
    }

    public boolean checkMedicine(String medicineName, MedicineAvailabilityChecker checker) {
        if (checker == null) {
            throw new IllegalArgumentException("Checker cannot be null.");
        }
        return checker.isAvailable(medicineName);
    }
}