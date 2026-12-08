public class PWDCustomer extends Customer {
    public PWDCustomer(int customerId, String name, String contactNumber) {
        super(customerId, name, contactNumber);
    }

    @Override
    public String getCategory() { return "PWD"; }

    @Override
    public boolean isPriority() { return true; }

    @Override
    public double getDiscountRate() { return 0.20; }
}