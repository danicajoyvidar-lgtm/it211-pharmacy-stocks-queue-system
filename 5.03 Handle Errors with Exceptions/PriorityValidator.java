public class PriorityValidator {
    public static boolean isEligible(Customer customer) {
        return customer != null && customer.isPriorityEligible();
    }

    public static void requirePriorityEligibility(Customer customer) {
        if (!isEligible(customer)) {
            throw new IllegalArgumentException(
                    "Priority lane is for Senior Citizens, PWDs, and pregnant customers.");
        }
    }
}
