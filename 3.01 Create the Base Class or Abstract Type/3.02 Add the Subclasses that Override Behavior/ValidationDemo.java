import java.time.LocalDate;

public class ValidationDemo {
    private static int refused = 0;
    private static int total = 0;

    private static void test(String label, Runnable badAction) {
        total++;
        try {
            badAction.run();
            System.out.println("NOT REFUSED (problem!) -> " + label);
        } catch (IllegalArgumentException e) {
            refused++;
            System.out.println("REFUSED  " + label + "\n         -> " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        LocalDate future = LocalDate.now().plusMonths(6);
        Medicine med = new Medicine(1, "Paracetamol", 50, future, 10);
        Customer cust = new RegularCustomer(1, "Ana Reyes", "09171234567");
        InventoryManager inv = new InventoryManager(1);
        inv.addMedicine(med);

        System.out.println("---- Medicine ----");
        test("Medicine with ID 0", () -> new Medicine(0, "X", 1, future, 1));
        test("Medicine with empty name", () -> new Medicine(2, "  ", 1, future, 1));
        test("Medicine with negative quantity", () -> med.setQuantity(-5));
        test("Medicine with no expiration date", () -> med.setExpirationDate(null));
        test("Medicine with negative minimum stock", () -> med.setMinimumStock(-1));

        System.out.println("---- Customer ----");
        test("Customer with ID 0", () -> new RegularCustomer(0, "Ben", "09171234567"));
        test("Customer with empty name", () -> cust.setName(""));
        test("Customer with letters in contact number", () -> cust.setContactNumber("abc123"));
        test("Customer with unknown category", () -> CustomerFactory.create(2, "Ben", "09171234567", "VIP"));

        System.out.println("---- InventoryManager ----");
        test("Add null medicine", () -> inv.addMedicine(null));
        test("Add medicine with duplicate ID", () -> inv.addMedicine(new Medicine(1, "Copy", 1, future, 1)));
        test("Update stock to negative", () -> inv.updateStock(1, -10));
        test("Update stock of unknown medicine", () -> inv.updateStock(99, 5));
        test("Remove unknown medicine", () -> inv.removeMedicine(99));

        System.out.println("---- PharmacyStaff ----");
        test("Staff with short password", () -> new PharmacyStaff(1, "Liza", "liza", "123"));
        test("Staff with empty username", () -> new PharmacyStaff(1, "Liza", " ", "secret123"));
        test("Staff with empty name", () -> new PharmacyStaff(1, "", "liza", "secret123"));

        System.out.println("---- Queue classes ----");
        QueueTicket ticket = new QueueTicket(1, 1, cust);
        test("Ticket with invalid status", () -> ticket.updateStatus("Lost"));
        test("Ticket with queue number 0", () -> new QueueTicket(1, 0, cust));
        test("Ticket without a customer", () -> new QueueTicket(1, 1, null));
        test("Lane with unknown type", () -> new QueueLane(1, "VIP"));
        test("Lane with ID 0", () -> new QueueLane(0, "Regular"));
        test("Add null ticket to a lane", () -> new QueueLane(1, "Regular").addTicket(null));
        QueueLane regular = new QueueLane(1, "Regular");
        QueueLane priority = new QueueLane(2, "Priority");
        QueueManager manager = new QueueManager(regular, priority, new PriorityValidator(),
                new QueueDisplay(), new NotificationService());
        test("Assign ticket to null customer", () -> manager.assignTicket(null));
        test("QueueManager with lanes in wrong order",
                () -> new QueueManager(priority, regular, new PriorityValidator(),
                        new QueueDisplay(), new NotificationService()));
        test("Display with negative numbers", () -> new QueueDisplay().refreshDisplay(-1, 0));

        System.out.println("---- Other classes ----");
        test("Notification with empty message", () -> new NotificationService().sendStaffAlert(" "));
        test("StockAlert with ID 0", () -> new StockAlert(0));
        test("Search with empty keyword", () -> new MedicineSearch(inv).searchByName(""));
        test("ExpirationMonitor with negative days", () -> new ExpirationMonitor().checkExpirationDate(med, -3));

        System.out.println("\nResult: " + refused + " of " + total + " bad inputs were refused.");
    }
}