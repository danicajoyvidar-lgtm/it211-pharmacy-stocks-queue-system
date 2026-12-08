public class SeniorCitizenCustomer extends Customer {
    public SeniorCitizenCustomer(int customerId, String name, String contactNumber) {
        super(customerId, name, contactNumber);
    }

    @Override
    public String getCategory() { return "Senior Citizen"; }

    @Override
    public boolean isPriority() { return true; }

    @Override
    public double getDiscountRate() { return 0.20; }
}