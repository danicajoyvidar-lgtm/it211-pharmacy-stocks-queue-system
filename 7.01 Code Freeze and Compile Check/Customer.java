public abstract class Customer extends NamedEntity {
    private final int age;
    private final String contact;

    protected Customer(String name, int age, String contact) {
        super(name, "Customer name");
        this.age = Validation.positiveInt(age, "Age");
        this.contact = Validation.requireText(contact, "Contact number");
    }

    public int getAge() { return age; }
    public String getContact() { return contact; }

    public abstract boolean isPriorityEligible();
    public abstract String getPriorityReason();
    public abstract String getQueueLane();

    @Override
    public String toString() {
        return getName() + " | Age: " + age + " | Contact: " + contact
                + " | Category: " + getPriorityReason();
    }
}
