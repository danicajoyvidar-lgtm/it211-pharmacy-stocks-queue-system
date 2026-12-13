import java.time.LocalDate;
 
/** Alerts for medicines that are not yet expired but expire within a number of days. */
public final class DaysBeforeExpiryRule implements ExpiryAlertRule {
    private final int days;
 
    public DaysBeforeExpiryRule(int days) {
        if (days < 0) throw new IllegalArgumentException("Days must not be negative.");
        this.days = days;
    }
 
    @Override
    public boolean shouldAlert(Medicine medicine) {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(days);
        return !medicine.getExpirationDate().isBefore(today)
                && !medicine.getExpirationDate().isAfter(limit);
    }
 
    @Override
    public String describe() {
        return "within the next " + days + " days";
    }
}
 
