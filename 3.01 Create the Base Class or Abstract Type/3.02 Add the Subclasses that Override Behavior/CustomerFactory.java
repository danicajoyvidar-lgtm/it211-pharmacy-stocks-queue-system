public class CustomerFactory {

    public static Customer create(int id, String name, String contact, String category) {
        if (category == null) {
            throw new IllegalArgumentException("Category is required.");
        }
        String c = category.trim();
        if (c.equalsIgnoreCase("Regular")) return new RegularCustomer(id, name, contact);
        if (c.equalsIgnoreCase("Senior Citizen")) return new SeniorCitizenCustomer(id, name, contact);
        if (c.equalsIgnoreCase("PWD")) return new PWDCustomer(id, name, contact);
        if (c.equalsIgnoreCase("Pregnant")) return new PregnantCustomer(id, name, contact);
        throw new IllegalArgumentException(
                "Category must be Regular, Senior Citizen, PWD, or Pregnant.");
    }
}