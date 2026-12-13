import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    private static final RuleConfiguration ruleConfiguration = RuleConfiguration.load();
    private static final QueueCallingPolicy callingPolicy = ruleConfiguration.createQueueCallingPolicy();
    private static final Notifier notifier = new ConsoleNotifier();
    private static final LowStockRule lowStockRule = ruleConfiguration.createLowStockRule();
    private static final ExpiryAlertRule expiryRule = ruleConfiguration.createExpiryAlertRule();

    private static final QueueManager queueManager = new QueueManager(callingPolicy, ruleConfiguration.getQueueCapacity());
    private static final InventoryManager inventory = new InventoryManager();
    private static final PharmacyStaff staffAccount = new PharmacyStaff("admin", "admin123");

    public static void main(String[] args) {
        addSampleMedicines();
        System.out.println("========================================");
        System.out.println(" PHARMACY QUEUE AND MEDICINE SYSTEM");
        System.out.println("========================================");

        while (true) {
            System.out.println("\nSELECT ACCESS");
            System.out.println("1. Staff");
            System.out.println("2. Customer");
            System.out.println("0. Exit");
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> staffLogin();
                case 2 -> customerMenu();
                case 0 -> {
                    System.out.println("Thank you for using the Pharmacy System.");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void staffLogin() {
        System.out.println("\n===== STAFF LOGIN =====");
        System.out.println("Demo username: admin");
        System.out.println("Demo password: admin123");
        String username = readText("Username: ");
        String password = readText("Password: ");

        if (staffAccount.login(username, password)) {
            System.out.println("Login successful.");
            staffMenu();
        } else {
            System.out.println("Incorrect username or password.");
        }
    }

    private static void staffMenu() {
        while (true) {
            System.out.println("\n========== STAFF DASHBOARD ==========");
            System.out.println("1. View customer and queue records");
            System.out.println("2. Call next customer");
            System.out.println("3. View current queue");
            System.out.println("4. View medicine inventory");
            System.out.println("5. Add medicine");
            System.out.println("6. Update medicine quantity");
            System.out.println("7. Check low-stock medicines");
            System.out.println("8. Check medicines nearing expiration");
            System.out.println("9. Search medicine");
            System.out.println("0. Logout");
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1 -> QueueDisplay.showAll(queueManager);
                    case 2 -> {
                        QueueTicket next = queueManager.callNext();
                        if (next == null) System.out.println("There are no waiting customers.");
                        else {
                            System.out.println("Now serving: " + next.getQueueNumber()
                                    + " - " + next.getCustomer().getName());
                            notifier.queueStatus(next, 0);
                        }
                    }
                    case 3 -> QueueDisplay.showCurrent(queueManager);
                    case 4 -> showInventory();
                    case 5 -> addMedicine();
                    case 6 -> updateMedicine();
                    case 7 -> StockAlert.showLowStock(inventory, lowStockRule, notifier);
                    case 8 -> ExpirationMonitor.showExpiring(inventory, expiryRule, notifier);
                    case 9 -> MedicineSearch.search(inventory, readText("Enter medicine name: "));
                    case 0 -> {
                        System.out.println("Logged out.");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void customerMenu() {
        while (true) {
            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. Get queue number");
            System.out.println("2. Check queue status");
            System.out.println("3. Check medicine availability");
            System.out.println("4. View currently serving number");
            System.out.println("0. Back");
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1 -> registerCustomer();
                    case 2 -> checkQueueStatus();
                    case 3 -> MedicineSearch.search(inventory, readText("Enter medicine name: "));
                    case 4 -> QueueDisplay.showCurrent(queueManager);
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void registerCustomer() {
        System.out.println("\n===== CUSTOMER REGISTRATION =====");
        String name = readText("Full name: ");
        int age = readInt("Age: ");
        String contact = readText("Contact number: ");

        boolean senior = readYesNo("Are you a Senior Citizen? (Y/N): ");
        boolean pwd = readYesNo("Are you a Person with Disability (PWD)? (Y/N): ");
        boolean pregnant = readYesNo("Are you pregnant? (Y/N): ");

        Customer customer;
        if (senior) {
            customer = new PriorityCustomer(name, age, contact, "Senior Citizen");
        } else if (pwd) {
            customer = new PriorityCustomer(name, age, contact, "PWD");
        } else if (pregnant) {
            customer = new PriorityCustomer(name, age, contact, "Pregnant");
        } else {
            customer = new RegularCustomer(name, age, contact);
        }

        String lane = customer.getQueueLane();
        if (customer.isPriorityEligible()) {
            System.out.println("You are eligible for the Priority Lane.");
        } else {
            System.out.println("You will be registered in the Regular Lane.");
        }

        QueueTicket ticket = queueManager.createTicket(customer, lane);
        System.out.println("\n===== QUEUE TICKET =====");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Lane: " + ticket.getLane());
        System.out.println("Your queue number: " + ticket.getQueueNumber());
        notifier.queueCreated(ticket);
    }

    private static void checkQueueStatus() {
        String number = readText("Enter your queue number (example R-001 or P-001): ");
        QueueTicket ticket = queueManager.findTicket(number);
        if (ticket == null) {
            System.out.println("Queue number not found. Please check the number and try again.");
        } else {
            notifier.queueStatus(ticket, queueManager.countAhead(ticket));
        }
    }

    private static void showInventory() {
        System.out.println("\n===== MEDICINE INVENTORY =====");
        if (inventory.getMedicines().isEmpty()) {
            System.out.println("No medicines recorded.");
            return;
        }
        for (Medicine medicine : inventory.getMedicines()) System.out.println(medicine);
    }

    private static void addMedicine() {
        System.out.println("\n===== ADD MEDICINE =====");
        String id = readText("Medicine ID: ");
        String name = readText("Medicine name: ");
        int quantity = readInt("Quantity: ");
        int minimum = readInt("Minimum stock quantity: ");
        LocalDate expiration = readDate("Expiration date (YYYY-MM-DD): ");
        inventory.addMedicine(new Medicine(id, name, quantity, minimum, expiration));
        System.out.println("Medicine added successfully.");
    }

    private static void updateMedicine() {
        String id = readText("Medicine ID to update: ");
        int quantity = readInt("New quantity: ");
        if (inventory.updateQuantity(id, quantity)) {
            System.out.println("Medicine quantity updated.");
        } else {
            System.out.println("Medicine ID not found.");
        }
    }

    private static void addSampleMedicines() {
        inventory.addMedicine(new Medicine("M001", "Paracetamol", 50, 10, LocalDate.now().plusMonths(12)));
        inventory.addMedicine(new Medicine("M002", "Amoxicillin", 5, 10, LocalDate.now().plusMonths(8)));
        inventory.addMedicine(new Medicine("M003", "Cetirizine", 25, 5, LocalDate.now().plusMonths(18)));
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            String value = readText(prompt).toUpperCase();
            if (value.equals("Y")) return true;
            if (value.equals("N")) return false;
            System.out.println("Please enter Y or N.");
        }
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            String value = readText(prompt);
            try {
                return LocalDate.parse(value);
            } catch (DateTimeParseException ex) {
                System.out.println("Use the format YYYY-MM-DD.");
            }
        }
    }
}
