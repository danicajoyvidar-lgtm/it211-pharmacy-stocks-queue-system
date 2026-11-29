public class PriorityValidator {

    public boolean validateEligibility(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        String c = customer.getCategory();
        return c.equals("Senior Citizen") || c.equals("PWD") || c.equals("Pregnant");
    }

    public String verifyCategory(Customer customer) {
        return validateEligibility(customer) ? "Priority" : "Regular";
    }
}

