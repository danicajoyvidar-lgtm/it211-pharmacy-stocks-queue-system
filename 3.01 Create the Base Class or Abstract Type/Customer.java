public class Customer extends Person {
    private String contactNumber;
    private String category; // Regular, Senior Citizen, PWD, or Pregnant

    public Customer(int customerId, String name, String contactNumber, String category) {
        super(customerId, name); // ID and name validation now live in Person
        setContactNumber(contactNumber);
        setCategory(category);
    }

    // Kept so existing code that calls getCustomerId() still compiles
    public int getCustomerId() { return getId(); }

    public String getContactNumber() { return contactNumber; }
    public String getCategory() { return category; }

    @Override
    public String getRole() { return "Customer"; }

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