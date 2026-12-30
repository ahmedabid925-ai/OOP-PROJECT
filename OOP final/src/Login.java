import javax.swing.*;

/** Login box. Returns the user, or null if cancelled. */
public class Login {
    static User show() {
        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        JLabel banner = Theme.title("+ MediCare Hospital");
        Object[] content = {banner, "Username:", username, "Password:", password, "Default: admin / admin123"};
        while (true) {
            int choice = JOptionPane.showConfirmDialog(null, content, "Hospital Login",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (choice != JOptionPane.OK_OPTION) {
                return null;
            }
            for (User u : DataStore.users) {
                if (u.username.equals(username.getText().trim())
                        && u.matches(new String(password.getPassword()))) {
                    return u;
                }
            }
            JOptionPane.showMessageDialog(null, "Invalid username or password.");
        }
    }
}
