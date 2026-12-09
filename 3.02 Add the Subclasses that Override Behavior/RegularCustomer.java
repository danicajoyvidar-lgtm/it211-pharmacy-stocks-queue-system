public final class RegularCustomer extends Customer {
    public RegularCustomer(String name, int age, String contact) {
        super(name, age, contact);
    }

    @Override
    public boolean isPriorityEligible() {
        return false;
    }

    @Override
    public String getPriorityReason() {
        return "Regular";
    }

    @Override
    public String getQueueLane() {
        return "REGULAR";
    }
}
