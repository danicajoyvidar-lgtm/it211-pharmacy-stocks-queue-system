public final class PriorityCustomer extends Customer {
    private final String priorityReason;

    public PriorityCustomer(String name, int age, String contact, String priorityReason) {
        super(name, age, contact);
        this.priorityReason = Validation.requireText(priorityReason, "Priority reason");
    }

    @Override
    public boolean isPriorityEligible() {
        return true;
    }

    @Override
    public String getPriorityReason() {
        return priorityReason;
    }

    @Override
    public String getQueueLane() {
        return "PRIORITY";
    }
}
