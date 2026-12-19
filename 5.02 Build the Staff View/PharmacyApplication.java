import java.time.LocalDate;
import java.util.List;

/** Coordinates pharmacy use cases so the console interface stays focused on input and output. */
public final class PharmacyApplication {
    private final RuleConfiguration rules = RuleConfiguration.load();
    private final Notifier notifier = new ConsoleNotifier();
    private final LowStockRule lowStockRule = rules.createLowStockRule();
    private final ExpiryAlertRule expiryRule = rules.createExpiryAlertRule();
    private final QueueManager queue = new QueueManager(
            rules.createQueueCallingPolicy(), rules.getQueueCapacity());
    private final InventoryManager inventory = new InventoryManager();
    private final PharmacyStaff staff = new PharmacyStaff("admin", "admin123");

    public PharmacyApplication() {
        inventory.addMedicine(new Medicine("M001", "Paracetamol", 50, 10, LocalDate.now().plusMonths(12)));
        inventory.addMedicine(new Medicine("M002", "Amoxicillin", 5, 10, LocalDate.now().plusMonths(8)));
        inventory.addMedicine(new Medicine("M003", "Cetirizine", 25, 5, LocalDate.now().plusMonths(18)));
    }

    public boolean login(String username, String password) { return staff.login(username, password); }
    public QueueTicket registerCustomer(String name, int age, String contact,
                                        boolean senior, boolean pwd, boolean pregnant) {
        Customer customer;
        if (senior) customer = new PriorityCustomer(name, age, contact, "Senior Citizen");
        else if (pwd) customer = new PriorityCustomer(name, age, contact, "PWD");
        else if (pregnant) customer = new PriorityCustomer(name, age, contact, "Pregnant");
        else customer = new RegularCustomer(name, age, contact);
        return queue.createTicket(customer, customer.getQueueLane());
    }
    public boolean isPriorityLane(QueueTicket ticket) { return ticket != null && ticket.getLane().equals("PRIORITY"); }
    public void notifyQueueCreated(QueueTicket ticket) { notifier.queueCreated(ticket); }
    public QueueTicket callNext() { return queue.callNext(); }
    public QueueTicket findTicket(String number) { return queue.findTicket(number); }
    public int countAhead(QueueTicket ticket) { return queue.countAhead(ticket); }
    public QueueTicket currentlyServing() { return queue.getCurrentlyServing(); }
    public List<QueueTicket> allTickets() { return queue.getAllTickets(); }
    public List<Medicine> medicines() { return inventory.getMedicines(); }
    public List<Medicine> lowStockMedicines() {
        java.util.ArrayList<Medicine> result = new java.util.ArrayList<>();
        for (Medicine medicine : inventory.getMedicines()) if (lowStockRule.isLowStock(medicine)) result.add(medicine);
        return result;
    }
    public List<Medicine> expiringMedicines() {
        java.util.ArrayList<Medicine> result = new java.util.ArrayList<>();
        for (Medicine medicine : inventory.getMedicines()) if (expiryRule.shouldAlert(medicine)) result.add(medicine);
        return result;
    }
    public void addMedicine(String id, String name, int quantity, int minimum, LocalDate expiration) {
        inventory.addMedicine(new Medicine(id, name, quantity, minimum, expiration));
    }
    public boolean updateMedicine(String id, int quantity) { return inventory.updateQuantity(id, quantity); }
    public Medicine findMedicine(String name) { return inventory.findByName(name); }
    public void searchMedicine(String name) { MedicineSearch.search(inventory, name); }
    public int activeTicketCount() { return queue.getActiveTicketCount(); }
    public int queueCapacity() { return rules.getQueueCapacity(); }
    public void showStaffDashboard() { StaffDashboard.show(this); }
    public void showAllQueueTickets() { QueueDisplay.showAll(queue); }
    public void showCurrentQueue() { QueueDisplay.showCurrent(queue); }
    public void showLowStockAlerts() { StockAlert.showLowStock(inventory, lowStockRule, notifier); }
    public void showExpiryAlerts() { ExpirationMonitor.showExpiring(inventory, expiryRule, notifier); }
    public boolean isMedicineAvailable(Medicine medicine) { return medicine != null && medicine.isAvailable(); }
    public boolean isLowStock(Medicine medicine) { return lowStockRule.isLowStock(medicine); }
    public boolean shouldAlertExpiry(Medicine medicine) { return expiryRule.shouldAlert(medicine); }
    public String expiryRuleDescription() { return expiryRule.describe(); }
    public void notifyLowStock(Medicine medicine) { notifier.lowStock(medicine); }
    public void notifyExpiring(Medicine medicine) { notifier.expiring(medicine); }
    public void notifyQueueStatus(QueueTicket ticket, int peopleAhead) { notifier.queueStatus(ticket, peopleAhead); }
}