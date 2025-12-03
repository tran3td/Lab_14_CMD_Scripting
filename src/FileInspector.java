import javax.swing.*;
import java.io.*;
import java.nio.file.*;

public class FileInspector {
    public static void main(String[] args) {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try {
            // JFileChooser set to src directory
            JFileChooser chooser = new JFileChooser(new File("src"));
            chooser.setDialogTitle("Select a text file to inspect");

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                System.out.println("Processing File: " + selectedFile.getName());
                System.out.println("--------------------------------------");

                // Read the file
                BufferedReader reader = Files.newBufferedReader(selectedFile.toPath());
                String line;

                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                    lineCount++;

                    if (!line.trim().isEmpty()) {
                        wordCount += line.trim().split("\\s+").length;
                    }

                    charCount += line.length();
                }

                // Summary
                System.out.println("\n===== Summary =====");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Total Lines: " + lineCount);
                System.out.println("Total Words: " + wordCount);
                System.out.println("Total Characters: " + charCount);
            } else {
                System.out.println("No file selected.");
            }
        }
        catch (Exception e) {
            System.out.println("⚠ Error: Unable to read the file.");
        }
    }
}