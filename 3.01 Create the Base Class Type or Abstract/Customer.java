public class Customer extends NamedEntity {
    private final int age;
    private final String contact;
    private final boolean seniorCitizen;
    private final boolean pwd;
    private final boolean pregnant;

    public Customer(String name, int age, String contact,
                    boolean seniorCitizen, boolean pwd, boolean pregnant) {
        super(name, "Customer name");
        this.age = Validation.positiveInt(age, "Age");
        this.contact = Validation.requireText(contact, "Contact number");
        this.seniorCitizen = seniorCitizen;
        this.pwd = pwd;
        this.pregnant = pregnant;
    }

    public int getAge() { return age; }
    public String getContact() { return contact; }

    public boolean isPriorityEligible() {
        return seniorCitizen || pwd || pregnant;
    }

    public String getPriorityReason() {
        if (seniorCitizen) return "Senior Citizen";
        if (pwd) return "PWD";
        if (pregnant) return "Pregnant";
        return "Regular";
    }

    @Override
    public String toString() {
        return getName() + " | Age: " + age + " | Contact: " + contact
                + " | Category: " + getPriorityReason();
    }
}
