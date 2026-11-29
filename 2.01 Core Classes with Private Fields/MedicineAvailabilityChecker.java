public class MedicineAvailabilityChecker {
    private final MedicineSearch search;

    public MedicineAvailabilityChecker(MedicineSearch search) {
        if (search == null) {
            throw new IllegalArgumentException("MedicineSearch cannot be null.");
        }
        this.search = search;
    }

    public String checkAvailability(String medicineName) {
        Medicine m = search.searchByName(medicineName);
        if (m == null) {
            return "Not found";
        }
        if (m.isExpired()) {
            return "Expired";
        }
        if (m.getQuantity() == 0) {
            return "Out of stock";
        }
        return "Available (" + m.getQuantity() + " in stock)";
    }

    public boolean isAvailable(String medicineName) {
        Medicine m = search.searchByName(medicineName);
        return m != null && m.isAvailable();
    }
}

