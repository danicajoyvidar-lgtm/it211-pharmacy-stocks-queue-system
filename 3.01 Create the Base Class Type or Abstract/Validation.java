import java.time.LocalDate;

public class Validation {
    public static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    public static int positiveInt(int value, String field) {
        if (value <= 0) throw new IllegalArgumentException(field + " must be greater than zero.");
        return value;
    }

    public static int nonNegativeInt(int value, String field) {
        if (value < 0) throw new IllegalArgumentException(field + " cannot be negative.");
        return value;
    }

    public static LocalDate validDate(LocalDate date, String field) {
        if (date == null) throw new IllegalArgumentException(field + " is required.");
        return date;
    }

    public static String validLane(String lane) {
        String value = requireText(lane, "Lane").toUpperCase();
        if (!value.equals("REGULAR") && !value.equals("PRIORITY")) {
            throw new IllegalArgumentException("Lane must be REGULAR or PRIORITY.");
        }
        return value;
    }

    public static String validStatus(String status) {
        String value = requireText(status, "Status").toUpperCase();
        if (!value.equals("WAITING") && !value.equals("SERVING") && !value.equals("SERVED")) {
            throw new IllegalArgumentException("Invalid queue status.");
        }
        return value;
    }
}
