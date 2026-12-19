import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Reads and writes the medicine inventory as a UTF-8 CSV file. */
public final class MedicineCsvStore {
    private static final String HEADER = "id,name,category,quantity,minimumQuantity,expirationDate";
    private final Path file;

    public MedicineCsvStore(Path file) {
        this.file = file;
    }

    public boolean exists() { return Files.exists(file); }

    public List<Medicine> load() throws IOException {
        List<Medicine> medicines = new ArrayList<>();
        Set<String> ids = new HashSet<>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            if (!HEADER.equals(header)) throw new IOException("CSV header is missing or invalid.");
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;
                try {
                    List<String> fields = parse(line);
                    if (fields.size() != 6) throw new IllegalArgumentException("expected 6 columns");
                    Medicine medicine = new Medicine(fields.get(0), fields.get(1), fields.get(2),
                            Integer.parseInt(fields.get(3)), Integer.parseInt(fields.get(4)),
                            LocalDate.parse(fields.get(5)));
                    if (!ids.add(medicine.getId().toLowerCase()))
                        throw new IllegalArgumentException("duplicate medicine ID " + medicine.getId());
                    medicines.add(medicine);
                } catch (IllegalArgumentException | DateTimeParseException ex) {
                    throw new IOException("Invalid data on line " + lineNumber + ": " + ex.getMessage(), ex);
                }
            }
        }
        return medicines;
    }

    public void save(List<Medicine> medicines) throws IOException {
        Path parent = file.toAbsolutePath().getParent();
        if (parent != null) Files.createDirectories(parent);
        try (BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            writer.write(HEADER);
            writer.newLine();
            for (Medicine medicine : medicines) {
                writer.write(csv(medicine.getId()) + "," + csv(medicine.getName()) + ","
                        + csv(medicine.getCategory()) + "," + medicine.getQuantity() + ","
                        + medicine.getMinimumQuantity() + "," + medicine.getExpirationDate());
                writer.newLine();
            }
        }
    }

    private static String csv(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private static List<String> parse(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (quoted) {
                if (ch == '"' && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"'); i++;
                } else if (ch == '"') quoted = false;
                else field.append(ch);
            } else if (ch == ',' ) {
                fields.add(field.toString()); field.setLength(0);
            } else if (ch == '"' && field.length() == 0) quoted = true;
            else field.append(ch);
        }
        if (quoted) throw new IllegalArgumentException("unterminated quoted field");
        fields.add(field.toString());
        return fields;
    }
}
