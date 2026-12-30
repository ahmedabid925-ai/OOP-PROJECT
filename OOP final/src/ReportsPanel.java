import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Shows reports. They can be exported to CSV (opens in Excel) or printed/saved as PDF. */
public class ReportsPanel extends JPanel {
    private final DefaultTableModel model = new DefaultTableModel();
    private final JTable table = new JTable(model);
    private String title = "Report";

    ReportsPanel(User user) {
        super(new BorderLayout(10, 10));
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addButton(bar, "Patient List", () -> show("Patient List", DataStore.patients,
                "ID", "Name", "Age", "Gender", "Phone", "Address", "Blood", "Disease"));
        addButton(bar, "Doctor List", () -> show("Doctor List", DataStore.doctors,
                "ID", "Name", "Department", "Qualification", "Phone", "Email", "Available"));
        addButton(bar, "Today's Appointments", () -> show("Todays Appointments",
                DataStore.appointments.stream().filter(a -> a.date.equals(Date.today())).toList(),
                "ID", "Patient", "Doctor", "Date", "Time", "Status"));
        if (user.role != Role.DOCTOR) addButton(bar, "Billing Report", () -> show("Billing Report", DataStore.bills,
                "ID", "Patient", "Amount", "Status", "Date"));
        addButton(bar, "Export CSV", this::exportCsv);
        addButton(bar, "Print / PDF", this::print);
        add(bar, BorderLayout.NORTH);
        Theme.style(table);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void addButton(JPanel panel, String text, Runnable action) {
        panel.add(Theme.button(text, Theme.TEAL, action));
    }

    void show(String name, List<? extends Record> records, String... columns) {
        title = name;
        model.setDataVector(new Object[0][0], columns);
        for (Record r : records) {
            model.addRow(r.toRow());
        }
    }

    void exportCsv() {
        try {
            Files.createDirectories(Paths.get("reports"));
            Path file = Paths.get("reports", title.replace(' ', '_') + "_" + System.currentTimeMillis() + ".csv");
            try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(file))) {
                for (int row = -1; row < model.getRowCount(); row++) { // row -1 = headings
                    StringBuilder line = new StringBuilder();
                    for (int col = 0; col < model.getColumnCount(); col++) {
                        String value = row < 0 ? model.getColumnName(col)
                                : String.valueOf(model.getValueAt(row, col));
                        if (value.matches("(?s)^[=+\\-@].*")) {
                            value = "'" + value; // stop Excel treating it as a formula
                        }
                        line.append('"').append(value.replace("\"", "\"\"")).append("\",");
                    }
                    out.println(line);
                }
            }
            JOptionPane.showMessageDialog(this, "Saved to " + file.toAbsolutePath());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Export failed: " + e.getMessage());
        }
    }

    private void print() {
        try {
            table.print(JTable.PrintMode.FIT_WIDTH, new java.text.MessageFormat(title), null);
        } catch (java.awt.print.PrinterException e) {
            JOptionPane.showMessageDialog(this, "Printing failed: " + e.getMessage());
        }
    }
}
