import java.time.LocalDate;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/** Coordinates pharmacy use cases and branch-specific services behind one application facade. */
public final class PharmacyApplication {
    private final RuleConfiguration rules = RuleConfiguration.load();
    private final Notifier notifier = new ConsoleNotifier();
    private final LowStockRule lowStockRule = rules.createLowStockRule();
    private final ExpiryAlertRule expiryRule = rules.createExpiryAlertRule();
    private final QueueManager queue = new QueueManager(
            rules.createQueueCallingPolicy(), rules.getQueueCapacity());
    private final InventoryManager inventory = new InventoryManager();
    private final MedicineCsvStore medicineStore = new MedicineCsvStore(Path.of("medicines.csv"));
    private final PharmacyStaff staff = new PharmacyStaff("admin", "admin123");

    public PharmacyApplication() {
        if (medicineStore.exists()) {
            try {
                for (Medicine medicine : medicineStore.load()) inventory.addMedicine(medicine);
            } catch (IOException | IllegalArgumentException ex) {
                System.out.println("Could not load medicine data from medicines.csv: " + ex.getMessage());
                System.out.println("Starting with the sample inventory; save changes to replace the damaged file.");
                addSampleMedicines();
            }
        } else {
            addSampleMedicines();
            saveMedicines();
        }
    }

    private void addSampleMedicines() {
        inventory.addMedicine(new Medicine("M001", "Paracetamol", "Pain relief", 50, 10,
                LocalDate.now().plusMonths(12)));
        inventory.addMedicine(new Medicine("M002", "Amoxicillin", "Antibiotic", 5, 10,
                LocalDate.now().plusMonths(8)));
        inventory.addMedicine(new Medicine("M003", "Cetirizine", "Allergy", 25, 5,
                LocalDate.now().plusMonths(18)));
    }

    private void saveMedicines() {
        try {
            medicineStore.save(inventory.getMedicines());
        } catch (IOException ex) {
            System.out.println("Could not save medicine data to medicines.csv: " + ex.getMessage());
        }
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

    public boolean isPriorityLane(QueueTicket ticket) {
        return ticket != null && ticket.getLane().equals("PRIORITY");
    }
    public void notifyQueueCreated(QueueTicket ticket) { notifier.queueCreated(ticket); }

    public QueueTicket callNext() {
        QueueTicket called = queue.callNext();
        QueueTicket approaching = queue.getNextWaiting();
        if (approaching != null) notifier.turnApproaching(approaching, 0);
        return called;
    }

    public QueueTicket findTicket(String number) { return queue.findTicket(number); }
    public int countAhead(QueueTicket ticket) { return queue.countAhead(ticket); }
    public QueueTicket currentlyServing() { return queue.getCurrentlyServing(); }
    public List<QueueTicket> allTickets() { return queue.getAllTickets(); }
    public List<Medicine> medicines() { return inventory.getMedicines(); }

    public void addMedicine(String id, String name, String category, int quantity,
                            int minimum, LocalDate expiration) {
        inventory.addMedicine(new Medicine(id, name, category, quantity, minimum, expiration));
        saveMedicines();
    }
    public boolean updateMedicine(String id, int quantity) {
        boolean updated = inventory.updateQuantity(id, quantity);
        if (updated) saveMedicines();
        return updated;
    }
    public Medicine findMedicine(String name) { return inventory.findByName(name); }
    public void searchMedicine(String name) { MedicineSearch.search(inventory, name); }
    public void showAllQueueTickets() { QueueDisplay.showAll(queue); }
    public void showCurrentQueue() { QueueDisplay.showCurrent(queue); }
    public void showPublicQueueBoard() { QueueDisplay.showPublicBoard(queue); }
    public void showLowStockAlerts() { StockAlert.showLowStock(inventory, lowStockRule, notifier); }
    public void showExpiryAlerts() { ExpirationMonitor.showExpiring(inventory, expiryRule, notifier); }
    public void notifyQueueStatus(QueueTicket ticket, int peopleAhead) {
        notifier.queueStatus(ticket, peopleAhead);
        if (ticket != null && ticket.getStatus().equals("WAITING") && peopleAhead <= 1) {
            notifier.turnApproaching(ticket, peopleAhead);
        }
    }
}
