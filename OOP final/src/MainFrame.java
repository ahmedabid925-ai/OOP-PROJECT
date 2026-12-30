import java.awt.BorderLayout;
import javax.swing.*;

/** Main window with a menu to open each form. */
public class MainFrame extends JFrame {
    private final User user;

    private HomePanel home() {
        return new HomePanel(user);
    }

    MainFrame(User user) {
        super("Hospital Management System");
        this.user = user;
        setSize(1280, 780);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JMenuBar bar = new JMenuBar();
        JMenu forms = new JMenu("Forms");
        addItem(forms, "Dashboard", () -> open(home()));
        addItem(forms, "Patients", () -> open(new PatientForm()));
        boolean admin = user.role == Role.ADMIN;
        if (admin) addItem(forms, "Doctors", () -> open(new DoctorForm()));
        addItem(forms, "Appointments", () -> open(new AppointmentForm()));
        if (user.role != Role.RECEPTIONIST) addItem(forms, "Medicines", () -> open(new MedicineForm()));
        if (user.role != Role.DOCTOR) addItem(forms, "Billing", () -> open(new BillingForm()));
        addItem(forms, "Reports", () -> open(new ReportsPanel(user)));
        if (admin) addItem(forms, "Users", () -> open(new UserForm(user)));

        JMenu file = new JMenu("File");
        if (admin) addItem(file, "Backup", this::backup);
        if (admin) addItem(file, "Restore", this::restore);
        addItem(file, "Logout", this::logout);
        addItem(file, "Exit", () -> System.exit(0));

        bar.add(file);
        bar.add(forms);
        setJMenuBar(bar);

        // coloured sidebar with the same choices as the Forms menu
        JPanel side = new JPanel(new java.awt.GridLayout(12, 1, 0, 6));
        side.setBackground(Theme.DARK);
        side.setBorder(BorderFactory.createEmptyBorder(15, 12, 15, 12));
        JLabel brand = new JLabel("+ MediCare", SwingConstants.CENTER);
        brand.setForeground(java.awt.Color.WHITE);
        brand.setFont(brand.getFont().deriveFont(java.awt.Font.BOLD, 22f));
        side.add(brand);
        for (int i = 0; i < forms.getItemCount(); i++) {
            JMenuItem item = forms.getItem(i);
            side.add(Theme.button(item.getText(), Theme.TEAL, item::doClick));
        }
        add(side, BorderLayout.WEST);
        open(home());
    }

    private void addItem(JMenu menu, String text, Runnable action) {
        JMenuItem item = new JMenuItem(text);
        item.addActionListener(e -> action.run());
        menu.add(item);
    }

    /** Replaces the screen with another one. */
    void open(JPanel panel) {
        BorderLayout layout = (BorderLayout) getContentPane().getLayout();
        java.awt.Component old = layout.getLayoutComponent(BorderLayout.CENTER);
        if (old != null) {
            remove(old); // keep the sidebar, replace only the page
        }
        add(panel, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private void backup() {
        try {
            DataStore.backup();
            JOptionPane.showMessageDialog(this, "Backup saved in the backup folder.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Backup failed: " + e.getMessage());
        }
    }

    private void restore() {
        if (JOptionPane.showConfirmDialog(this, "Replace current data with the backup?",
                "Restore", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            DataStore.restore();
            open(home());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Restore failed: " + e.getMessage());
        }
    }

    private void logout() {
        dispose(); // the next user gets a new window with their own menu
        User next = Login.show();
        if (next == null) {
            System.exit(0);
        }
        new MainFrame(next).setVisible(true);
    }
}
