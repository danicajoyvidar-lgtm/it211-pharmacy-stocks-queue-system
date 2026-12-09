import java.time.LocalDate;

public class ValidationTest {
    public static void main(String[] args) {
        System.out.println("Running basic validation tests...");

        try {
            Customer customer = new Customer("", 30, "09123456789", false, false, false);
            System.out.println("FAIL: Empty customer name was accepted: " + customer);
        } catch (IllegalArgumentException ex) {
            System.out.println("PASS: Empty customer name was rejected.");
        }

        try {
            Medicine medicine = new Medicine("M100", "Test Medicine", -1, 5, LocalDate.now().plusDays(30));
            System.out.println(medicine);
            System.out.println("FAIL: Negative quantity was accepted.");
        } catch (IllegalArgumentException ex) {
            System.out.println("PASS: Negative quantity was rejected.");
        }

        try {
            Customer customer = new Customer("Test Customer", 30, "09123456789", false, false, false);
            System.out.println("PASS: Valid customer was accepted: " + customer);
        } catch (IllegalArgumentException ex) {
            System.out.println("FAIL: Valid customer was rejected.");
        }
    }
}
