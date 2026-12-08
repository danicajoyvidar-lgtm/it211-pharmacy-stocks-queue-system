public class RegularCustomer extends Customer {
    public RegularCustomer(int customerId, String name, String contactNumber) {
        super(customerId, name, contactNumber);
    }

    @Override
    public String getCategory() { return "Regular"; }

    @Override
    public boolean isPriority() { return false; }

    @Override
    public double getDiscountRate() { return 0.0; }
}