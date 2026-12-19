/** Defines when a medicine should trigger an expiration alert. */
public interface ExpiryAlertRule {
    boolean shouldAlert(Medicine medicine);
    String describe();
}