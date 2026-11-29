public class MedicineSearch {
    private String searchKeyword;
    private final InventoryManager inventory;

    public MedicineSearch(InventoryManager inventory) {
        if (inventory == null) {
            throw new IllegalArgumentException("InventoryManager cannot be null.");
        }
        this.inventory = inventory;
        this.searchKeyword = "";
    }

    public String getSearchKeyword() { return searchKeyword; }

    
    public Medicine searchByName(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("Search keyword cannot be empty.");
        }
        this.searchKeyword = keyword.trim();
        for (Medicine m : inventory.getMedicines()) {
            if (m.getMedicineName().toLowerCase().contains(searchKeyword.toLowerCase())) {
                return m;
            }
        }
        return null;
    }
}
