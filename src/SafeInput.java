import javax.swing.*;

public class SafeInput {

    /**
     * Gets a non-empty String from the user.
     */
    public static String getNonZeroLenString(JFrame parent, String prompt) {
        String input;
        do {
            input = JOptionPane.showInputDialog(parent, prompt);
            if (input == null) {
                JOptionPane.showMessageDialog(parent, "Input cannot be canceled. Please enter something.");
                continue;
            }
            input = input.trim();
            if (input.length() == 0) {
                JOptionPane.showMessageDialog(parent, "Input cannot be blank.");
            }
        } while (input.length() == 0);
        return input;
    }

    /**
     * Gets an integer from the user within a min–max range.
     */
    public static int getRangedInt(JFrame parent, String prompt, int low, int high) {
        int num = 0;
        boolean valid = false;

        do {
            String input = JOptionPane.showInputDialog(parent,
                    prompt + " [" + low + " – " + high + "]");
            if (input == null) {
                JOptionPane.showMessageDialog(parent, "Input cannot be canceled.");
                continue;
            }
            try {
                num = Integer.parseInt(input);
                if (num >= low && num <= high) {
                    valid = true;
                } else {
                    JOptionPane.showMessageDialog(parent,
                            "Number must be between " + low + " and " + high + ".");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(parent, "Please enter a valid whole number.");
            }
        } while (!valid);

        return num;
    }

    /**
     * Yes/No confirmation (returns true for yes, false for no)
     */
    public static boolean getYNConfirm(JFrame parent, String prompt) {
        int result = JOptionPane.showConfirmDialog(parent, prompt,
                "Confirm", JOptionPane.YES_NO_OPTION);
        return result == JOptionPane.YES_OPTION;
    }
}