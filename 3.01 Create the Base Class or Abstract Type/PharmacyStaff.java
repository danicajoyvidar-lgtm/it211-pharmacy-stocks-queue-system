public class PharmacyStaff extends Person {
    private final String username;
    private String password;

    public PharmacyStaff(int staffId, String staffName, String username, String password) {
        super(staffId, staffName);
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        this.username = username.trim();
        setPassword(password);
    }

    // Kept so existing code (menus, demos) still compiles
    public int getStaffId() { return getId(); }
    public String getStaffName() { return getName(); }
    public void setStaffName(String staffName) { setName(staffName); }

    public String getUsername() { return username; }

    @Override
    public String getRole() { return "Pharmacy Staff"; }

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