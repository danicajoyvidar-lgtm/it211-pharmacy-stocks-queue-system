public class Customer {
    private final int customerId;
    private String name;
    private String contactNumber;
    private String category; // Regular, Senior Citizen, PWD, or Pregnant

    public Customer(int customerId, String name, String contactNumber, String category) {
        if (customerId <= 0) {
            throw new IllegalArgumentException("Customer ID must be a positive number.");
        }
        this.customerId = customerId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.category = category;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
    public String getCategory() { return category; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setContactNumber(String contactNumber) {
        if (contactNumber == null || !contactNumber.matches("\\d{7,11}")) {
            throw new IllegalArgumentException("Contact number must be 7 to 11 digits.");
        }
        this.contactNumber = contactNumber;
    }

    public void setCategory(String category) {
        if (category == null) {
            throw new IllegalArgumentException("Category is required.");
        }
        String c = category.trim();
        if (c.equalsIgnoreCase("Regular")) this.category = "Regular";
        else if (c.equalsIgnoreCase("Senior Citizen")) this.category = "Senior Citizen";
        else if (c.equalsIgnoreCase("PWD")) this.category = "PWD";
        else if (c.equalsIgnoreCase("Pregnant")) this.category = "Pregnant";
        else throw new IllegalArgumentException(
                "Category must be Regular, Senior Citizen, PWD, or Pregnant.");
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
