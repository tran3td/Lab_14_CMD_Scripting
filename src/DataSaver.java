import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class DataSaver {
    public static void main(String[] args) {
        ArrayList<String> records = new ArrayList<>();
        int id = 1;
        boolean addMore;

        System.out.println("=== Data Entry Utility ===");

        do {
            String first = SafeInput.getNonZeroLenString(null, "Enter First Name");
            String last  = SafeInput.getNonZeroLenString(null, "Enter Last Name");
            String email = SafeInput.getNonZeroLenString(null, "Enter Email");
            int yob      = SafeInput.getRangedInt(null, "Enter Year of Birth", 1900, 2025);

            // Create zero-padded ID number (6 digits)
            String idStr = String.format("%06d", id);
            id++;

            // CSV record format
            String rec = first + ", " + last + ", " + idStr + ", " + email + ", " + yob;
            records.add(rec);

            addMore = SafeInput.getYNConfirm(null, "Add another record?");
        } while (addMore);

        // Ask for filename
        String fileName = SafeInput.getNonZeroLenString(null, "Enter file name (no extension)") + ".csv";
        Path filePath = Path.of("src", fileName);

        try {
            Files.write(filePath, records);
            System.out.println("\nFile saved successfully!");
            System.out.println("Location: " + filePath.toAbsolutePath());
        }
        catch (IOException e) {
            System.out.println("⚠ ERROR: Unable to save file.");
        }
    }
}