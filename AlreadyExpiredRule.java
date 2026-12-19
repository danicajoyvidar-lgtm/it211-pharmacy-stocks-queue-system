import java.time.LocalDate;

/** Alerts medicines whose expiration date has passed. */
public final class AlreadyExpiredRule implements ExpiryAlertRule {
    @Override
    public boolean shouldAlert(Medicine medicine) {
        return medicine.getExpirationDate().isBefore(LocalDate.now());
    }

    @Override
    public String describe() {
        return "already expired";
    }
}