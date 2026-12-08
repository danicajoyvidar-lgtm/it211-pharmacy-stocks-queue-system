/**
 * Base class for every human in the system (Customer, PharmacyStaff).
 * Holds the fields and behavior they share: an ID and a name.
 * It does not mention any subclass.
 */
public abstract class Person {
    private final int id;
    private String name;

    protected Person(int id, String name) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive number.");
        }
        this.id = id;
        setName(name); // reuse the validation in one place
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    /** Each subclass says what kind of person it is. */
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " #" + id + " - " + name;
    }
}