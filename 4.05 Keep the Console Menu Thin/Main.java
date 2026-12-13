import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/** Console interface: reads input, delegates use cases, and presents their results. */
public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final PharmacyApplication app = new PharmacyApplication();

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println(" PHARMACY QUEUE AND MEDICINE SYSTEM");
        System.out.println("========================================");
        while (true) {
            System.out.println("\nSELECT ACCESS\n1. Staff\n2. Customer\n0. Exit");
            switch (readInt("Enter choice: ")) {
                case 1 -> staffLogin();
                case 2 -> customerMenu();
                case 0 -> { System.out.println("Thank you for using the Pharmacy System."); return; }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void staffLogin() {
        System.out.println("\n===== STAFF LOGIN =====\nDemo username: admin\nDemo password: admin123");
        if (app.login(readText("Username: "), readText("Password: "))) {
            System.out.println("Login successful."); staffMenu();
        } else System.out.println("Incorrect username or password.");
    }

    private static void staffMenu() {
        while (true) {
            System.out.println("\n========== STAFF DASHBOARD ==========");
            System.out.println("1. View customer and queue records\n2. Call next customer\n3. View current queue\n4. View medicine inventory\n5. Add medicine\n6. Update medicine quantity\n7. Check low-stock medicines\n8. Check medicines nearing expiration\n9. Search medicine\n0. Logout");
            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> showTickets();
                    case 2 -> showCalledCustomer(app.callNext());
                    case 3 -> showCurrent();
                    case 4 -> showInventory();
                    case 5 -> addMedicine();
                    case 6 -> updateMedicine();
                    case 7 -> showLowStock();
                    case 8 -> showExpiring();
                    case 9 -> showMedicine(app.findMedicine(readText("Enter medicine name: ")));
                    case 0 -> { System.out.println("Logged out."); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException ex) { System.out.println("Error: " + ex.getMessage()); }
        }
    }

    private static void customerMenu() {
        while (true) {
            System.out.println("\n========== CUSTOMER MENU ==========");
            System.out.println("1. Get queue number\n2. Check queue status\n3. Check medicine availability\n4. View currently serving number\n0. Back");
            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1 -> registerCustomer();
                    case 2 -> checkQueueStatus();
                    case 3 -> showMedicine(app.findMedicine(readText("Enter medicine name: ")));
                    case 4 -> showCurrent();
                    case 0 -> { return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException ex) { System.out.println("Error: " + ex.getMessage()); }
        }
    }

    private static void registerCustomer() {
        System.out.println("\n===== CUSTOMER REGISTRATION =====");
        QueueTicket ticket = app.registerCustomer(readText("Full name: "), readInt("Age: "),
                readText("Contact number: "), readYesNo("Are you a Senior Citizen? (Y/N): "),
                readYesNo("Are you a Person with Disability (PWD)? (Y/N): "),
                readYesNo("Are you pregnant? (Y/N): "));
        System.out.println(app.isPriorityLane(ticket)
                ? "You are eligible for the Priority Lane."
                : "You will be registered in the Regular Lane.");
        System.out.println("\n===== QUEUE TICKET =====\nCustomer: " + ticket.getCustomer().getName()
                + "\nLane: " + ticket.getLane() + "\nYour queue number: " + ticket.getQueueNumber());
        app.notifyQueueCreated(ticket);
    }

    private static void checkQueueStatus() {
        QueueTicket ticket = app.findTicket(readText("Enter your queue number (example R-001 or P-001): "));
        if (ticket == null) System.out.println("Queue number not found. Please check the number and try again.");
        else app.notifyQueueStatus(ticket, app.countAhead(ticket));
    }
    private static void showCalledCustomer(QueueTicket ticket) {
        if (ticket == null) System.out.println("There are no waiting customers.");
        else { System.out.println("Now serving: " + ticket.getQueueNumber() + " - " + ticket.getCustomer().getName()); app.notifyQueueStatus(ticket, 0); }
    }
    private static void showCurrent() {
        QueueTicket ticket = app.currentlyServing();
        System.out.println("\n===== CURRENT QUEUE =====");
        if (ticket == null) System.out.println("No customer is currently being served.");
        else System.out.println("Now serving: " + ticket.getQueueNumber() + " (" + ticket.getLane() + ") - " + ticket.getCustomer().getName());
    }
    private static void showTickets() {
        List<QueueTicket> tickets = app.allTickets();
        System.out.println("\n===== QUEUE LIST =====");
        if (tickets.isEmpty()) System.out.println("No queue records yet.");
        else for (QueueTicket ticket : tickets) System.out.println(ticket);
    }
    private static void showInventory() {
        List<Medicine> medicines = app.medicines();
        System.out.println("\n===== MEDICINE INVENTORY =====");
        if (medicines.isEmpty()) System.out.println("No medicines recorded.");
        else for (Medicine medicine : medicines) System.out.println(medicine);
    }
    private static void addMedicine() {
        System.out.println("\n===== ADD MEDICINE =====");
        app.addMedicine(readText("Medicine ID: "), readText("Medicine name: "), readInt("Quantity: "),
                readInt("Minimum stock quantity: "), readDate("Expiration date (YYYY-MM-DD): "));
        System.out.println("Medicine added successfully.");
    }
    private static void updateMedicine() {
        if (app.updateMedicine(readText("Medicine ID to update: "), readInt("New quantity: ")))
            System.out.println("Medicine quantity updated.");
        else System.out.println("Medicine ID not found.");
    }
    private static void showLowStock() {
        List<Medicine> medicines = app.lowStockMedicines();
        if (medicines.isEmpty()) System.out.println("No low-stock medicines.");
        else for (Medicine medicine : medicines) app.notifyLowStock(medicine);
    }
    private static void showExpiring() {
        List<Medicine> medicines = app.expiringMedicines();
        if (medicines.isEmpty()) System.out.println("No medicines expiring " + app.expiryRuleDescription() + ".");
        else for (Medicine medicine : medicines) app.notifyExpiring(medicine);
    }
    private static void showMedicine(Medicine medicine) {
        if (medicine == null) { System.out.println("Medicine not found in the pharmacy inventory."); return; }
        System.out.println("Medicine: " + medicine.getName());
        boolean available = app.isMedicineAvailable(medicine);
        System.out.println("Availability: " + (available ? "AVAILABLE" : "NOT AVAILABLE"));
        if (available) System.out.println("Quantity available: " + medicine.getQuantity());
    }
    private static String readText(String prompt) { System.out.print(prompt); return input.nextLine().trim(); }
    private static int readInt(String prompt) {
        while (true) {
            String value = readText(prompt);
            try { return Integer.parseInt(value); }
            catch (NumberFormatException ex) { System.out.println("Please enter a valid whole number."); }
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
            try { return LocalDate.parse(readText(prompt)); }
            catch (DateTimeParseException ex) { System.out.println("Use the format YYYY-MM-DD."); }
        }
    }
}
