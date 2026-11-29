public class PharmacyStaff {
    private final int staffId;
    private String staffName;
    private final String username;
    private String password;

    public PharmacyStaff(int staffId, String staffName, String username, String password) {
        if (staffId <= 0) {
            throw new IllegalArgumentException("Staff ID must be a positive number.");
        }
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        this.staffId = staffId;
        this.username = username.trim();
        this.staffName = staffName.trim();
        this.password = password;
    }

    public int getStaffId() { return staffId; }
    public String getStaffName() { return staffName; }
    public String getUsername() { return username; }
    

    public void setStaffName(String staffName) {
        if (staffName == null || staffName.trim().isEmpty()) {
            throw new IllegalArgumentException("Staff name cannot be empty.");
        }
        this.staffName = staffName.trim();
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters.");
        }
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public QueueTicket manageQueue(QueueManager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("QueueManager cannot be null.");
        }
        return manager.callNextCustomer();
    }

    public void updateInventory(InventoryManager inventory, int medicineId, int quantity) {
        if (inventory == null) {
            throw new IllegalArgumentException("InventoryManager cannot be null.");
        }
        inventory.updateStock(medicineId, quantity);
    }
}
