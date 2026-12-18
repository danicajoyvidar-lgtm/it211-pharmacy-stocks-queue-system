/** Raised when an inventory entry reuses an existing medicine ID. */
public final class DuplicateMedicineException extends IllegalArgumentException {
    public DuplicateMedicineException(String medicineId) {
        super("A medicine with ID '" + medicineId + "' already exists.");
    }
}
