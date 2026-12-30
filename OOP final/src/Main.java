import javax.swing.*;

/** Start of the program: load the files, log in, open the main window. */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Theme.install();
            try {
                DataStore.load();
            } catch (Exception e) {
                // Stop here, so that damaged files are never overwritten
                JOptionPane.showMessageDialog(null, "Could not load the data files:\n" + e);
                return;
            }
            User user = Login.show();
            if (user != null) {
                new MainFrame(user).setVisible(true);
            }
        });
    }
}
