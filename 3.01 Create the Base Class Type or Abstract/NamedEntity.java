public abstract class NamedEntity {
    private String name;

    protected NamedEntity(String name, String fieldName) {
        this.name = Validation.requireText(name, fieldName);
    }

    public String getName() {
        return name;
    }

    protected void setName(String name, String fieldName) {
        this.name = Validation.requireText(name, fieldName);
    }
}
