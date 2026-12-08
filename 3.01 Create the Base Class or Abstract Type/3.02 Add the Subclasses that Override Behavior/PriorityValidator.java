public class PriorityValidator {

    // No type check: each Customer subclass decides for itself.
    public boolean validateEligibility(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        return customer.isPriority();
    }

    public String verifyCategory(Customer customer) {
        return validateEligibility(customer) ? "Priority" : "Regular";
    }
}