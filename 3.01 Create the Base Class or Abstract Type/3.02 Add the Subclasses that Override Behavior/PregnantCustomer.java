public class PregnantCustomer extends Customer {
    public PregnantCustomer(int customerId, String name, String contactNumber) {
        super(customerId, name, contactNumber);
    }

    @Override
    public String getCategory() { return "Pregnant"; }

    @Override
    public boolean isPriority() { return true; }

    @Override
    public double getDiscountRate() { return 0.0; }
}