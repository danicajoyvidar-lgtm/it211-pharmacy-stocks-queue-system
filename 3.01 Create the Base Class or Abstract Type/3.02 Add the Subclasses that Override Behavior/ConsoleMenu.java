import java.time.LocalDate;
import java.util.Scanner;

/**
 * Console menu for task 2.03.
 * Flow: load medicines -> for each customer: details -> medicine check
 *       -> queue number -> stock alerts -> staff serves everyone in order.
 * It only calls the Core Classes and holds no rules.
 */
public class ConsoleMenu {
    private final Scanner in = new Scanner(System.in);
    private final InventoryManager inventory = new InventoryManager(1);
    private final MedicineAvailabilityChecker checker =
            new MedicineAvailabilityChecker(new MedicineSearch(inventory));
    private final NotificationService notifier = new NotificationService();
    private final QueueManager queueManager = new QueueManager(
            new QueueLane(1, "Regular"), new QueueLane(2, "Priority"),
            new PriorityValidator(), new QueueDisplay(), notifier);
    private final PharmacyStaff staff = new PharmacyStaff(1, "Liza", "liza", "secret123");
    private int nextCustomerId = 1;

    public void run() {
        showWelcome();
        loadMedicines();
        do {
            Customer customer = askCustomer();
            showCustomerInfo(customer);
            checkMedicine(customer);
            getQueueNumber(customer);
        } while (askYesNo("Add another customer?"));
        sendStockAlerts();
        serveAllCustomers();
        showGoodbye();
    }

    private void showWelcome() {
        System.out.println("=== Pharmacy Stocks and Queue Management ===");
    }

    private void loadMedicines() {
        LocalDate expiry = LocalDate.now().plusYears(1);
        inventory.addMedicine(new Medicine(1, "Paracetamol", 120, expiry, 20));
        inventory.addMedicine(new Medicine(2, "Amoxicillin", 0, expiry, 10));
        inventory.addMedicine(new Medicine(3, "Cetirizine", 8, expiry, 10));
    }

    private Customer askCustomer() {
        System.out.print("Name: ");
        String name = in.nextLine();
        System.out.print("Contact number: ");
        String contact = in.nextLine();
        System.out.print("Category (Regular / Senior Citizen / PWD / Pregnant): ");
        String category = in.nextLine();
        return CustomerFactory.create(nextCustomerId++, name, contact, category);
    }

    private void showCustomerInfo(Customer customer) {
        System.out.println(customer.getCategory() + " customer"
                + " | lane: " + (customer.isPriority() ? "Priority" : "Regular")
                + " | discount: " + (int) (customer.getDiscountRate() * 100) + "%");
    }

    private void checkMedicine(Customer customer) {
        System.out.print("Medicine to check: ");
        String medicine = in.nextLine();
        customer.checkMedicine(medicine, checker);
        System.out.println(medicine.trim() + ": " + checker.checkAvailability(medicine));
    }

    private void getQueueNumber(Customer customer) {
        QueueTicket ticket = customer.requestQueueNumber(queueManager);
        System.out.println("Your queue number: " + ticket.getQueueNumber());
    }

    private void sendStockAlerts() {
        for (StockAlert alert : inventory.generateStockAlerts()) {
            alert.sendStockAlert(notifier);
        }
    }

    private void serveAllCustomers() {
        QueueTicket served = staff.manageQueue(queueManager);
        while (served != null) {
            System.out.println("Ticket #" + served.getQueueNumber()
                    + " (" + served.getCustomer().getCategory() + ") status: " + served.getStatus());
            served = staff.manageQueue(queueManager);
        }
    }

    private boolean askYesNo(String question) {
        System.out.print(question + " (y/n): ");
        return in.nextLine().trim().equalsIgnoreCase("y");
    }

    private void showGoodbye() {
        System.out.println("Done. Thank you!");
    }
}