import javax.swing.JOptionPane;

public class LoginApp {
    public static void main(String[] args) {

        // Get username
        String username = JOptionPane.showInputDialog(null, "Enter Username:");

        // Get password
        String password = JOptionPane.showInputDialog(null, "Enter Password:");

        // Role options
        String[] options = {"USER", "STUDENT", "ADMIN"};

        int choice = JOptionPane.showOptionDialog(
                null,
                "Select Role:",
                "Role Selection",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        // If nothing selected
        if (choice == -1) {
            JOptionPane.showMessageDialog(null, "No role selected");
            return;
        }

        // Get selected role
        String role = options[choice];

        // Display results
        JOptionPane.showMessageDialog(
                null,
                "Username: " + username +
                "\nPassword: " + password +
                "\nRole: " + role
        );
    }
}