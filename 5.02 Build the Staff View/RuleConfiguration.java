import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Loads rule choices from rule-config.properties so variants can be changed without code edits. */
public final class RuleConfiguration {
    private final Properties values = new Properties();

    private RuleConfiguration() {
        String configPath = System.getProperty("pharmacy.rules.config", "rule-config.properties");
        Path path = Path.of(configPath);
        if (!Files.isRegularFile(path)) {
            throw new IllegalStateException("Rule configuration file not found: " + path.toAbsolutePath());
        }
        try (InputStream input = Files.newInputStream(path)) {
            values.load(input);
        } catch (IOException ex) {
            throw new IllegalStateException("Could not read rule configuration file: " + path, ex);
        }
    }

    public static RuleConfiguration load() {
        return new RuleConfiguration();
    }

    public LowStockRule createLowStockRule() {
        return switch (get("lowStock", "minimum").toLowerCase()) {
            case "minimum" -> new MinimumQuantityLowStockRule();
            case "out-of-stock" -> new OutOfStockLowStockRule();
            case "fixed-threshold" -> new FixedThresholdLowStockRule(getNonNegativeInt("lowStock.threshold", 10));
            default -> throw invalid("lowStock", "minimum, out-of-stock, or fixed-threshold");
        };
    }

    public ExpiryAlertRule createExpiryAlertRule() {
        return switch (get("expiry", "days-before").toLowerCase()) {
            case "days-before" -> new DaysBeforeExpiryRule(getNonNegativeInt("expiry.days", 30));
            case "already-expired" -> new AlreadyExpiredRule();
            default -> throw invalid("expiry", "days-before or already-expired");
        };
    }

    public QueueCallingPolicy createQueueCallingPolicy() {
        return switch (get("queue", "priority-first").toLowerCase()) {
            case "priority-first" -> new PriorityFirstQueueCallingPolicy();
            case "regular-first" -> new RegularFirstQueueCallingPolicy();
            default -> throw invalid("queue", "priority-first or regular-first");
        };
    }

    public int getQueueCapacity() {
        String value = values.getProperty("queue.capacity");
        if (value == null || value.isBlank()) return 50;
        try {
            return Validation.positiveInt(Integer.parseInt(value.trim()), "Queue capacity");
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("queue.capacity must be a whole number.", ex);
        }
    }

    private String get(String key, String defaultValue) {
        return values.getProperty(key, defaultValue).trim();
    }

    private int getNonNegativeInt(String key, int defaultValue) {
        String value = values.getProperty(key);
        if (value == null || value.isBlank()) return defaultValue;
        try {
            return Validation.nonNegativeInt(Integer.parseInt(value.trim()), key);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(key + " must be a whole number.", ex);
        }
    }

    private IllegalArgumentException invalid(String key, String choices) {
        return new IllegalArgumentException("Invalid " + key + " rule. Choose: " + choices + ".");
    }
}