import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.JFileChooser;

public class FileScan {

    public static void main(String[] args) {

        File fileToScan = null;

        // ---------------------------------------------------------
        // PART 1: Command-line argument mode (NO JFileChooser)
        // ---------------------------------------------------------
        if (args.length > 0) {
            String fileName = args[0];
            fileToScan = new File(fileName);

            // If the file doesn't exist, exit gracefully
            if (!fileToScan.exists() || !fileToScan.isFile()) {
                System.out.println("ERROR: File not found -> " + fileName);
                return;
            }
        }

        // ---------------------------------------------------------
        // PART 2: JFileChooser mode (NO command-line argument)
        // ---------------------------------------------------------
        else {
            JFileChooser chooser = new JFileChooser(".");
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                fileToScan = chooser.getSelectedFile();
            } else {
                System.out.println("No file selected. Exiting...");
                return;
            }
        }

        // ---------------------------------------------------------
        // PART 3: Process the selected file
        // ---------------------------------------------------------
        scanFile(fileToScan);
    }


    // ============================================================
    // METHOD: scanFile
    // Counts lines, words, characters — same logic as Lab 12
    // ============================================================
    public static void scanFile(File file) {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (Scanner inFile = new Scanner(file)) {

            while (inFile.hasNextLine()) {
                String line = inFile.nextLine();
                lineCount++;

                // Count characters including spaces (excluding newline)
                charCount += line.length();

                // Split words
                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("ERROR reading file: " + e.getMessage());
            return;
        }

        // ---------------------------------------------------------
        // Print results
        // ---------------------------------------------------------
        System.out.println("=======================================");
        System.out.println(" File Scanned: " + file.getName());
        System.out.println("=======================================");
        System.out.println(" Lines:       " + lineCount);
        System.out.println(" Words:       " + wordCount);
        System.out.println(" Characters:  " + charCount);
        System.out.println("=======================================");
    }
}