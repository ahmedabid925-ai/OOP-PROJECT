import java.awt.*;
import javax.swing.*;

/** Dashboard: coloured summary cards and a low-stock alert. */
public class HomePanel extends JPanel {
    private static final int LOW_STOCK = 50;

    HomePanel(User user) {
        super(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        double paid = 0, due = 0;
        for (Bill b : DataStore.bills) {
            if (b.status == PaymentStatus.Paid) paid += b.amount;
            else due += b.amount;
        }
        add(Theme.title("Welcome, " + user.username + "  (" + Date.today() + ")"), BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 3, 15, 15));
        card(cards, "Patients", DataStore.patients.size(), Theme.TEAL);
        card(cards, "Doctors", DataStore.doctors.size(), Theme.GREEN);
        card(cards, "Appointments today", DataStore.appointments.stream()
                .filter(a -> a.date.equals(Date.today())).count(), Theme.ORANGE);
        card(cards, "Medicines", DataStore.medicines.size(), Theme.PURPLE);
        if (user.role != Role.DOCTOR) {
        card(cards, "Money received", String.format("%.2f", paid), Theme.DARK);
        card(cards, "Money due", String.format("%.2f", due), Theme.RED);
        }
        add(cards, BorderLayout.CENTER);

        StringBuilder low = new StringBuilder();
        for (Medicine m : DataStore.medicines) {
            if (m.quantity < LOW_STOCK) {
                low.append(m.name).append(" (").append(m.quantity).append(" left)\n");
            }
        }
        JTextArea alert = new JTextArea(low.length() == 0 ? "All medicines are well stocked." : low.toString(), 5, 20);
        alert.setEditable(false);
        JScrollPane scroll = new JScrollPane(alert);
        scroll.setBorder(BorderFactory.createTitledBorder("Low stock (below " + LOW_STOCK + ")"));
        add(scroll, BorderLayout.SOUTH);
    }

    private void card(JPanel parent, String title, Object value, Color color) {
        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(color);
        JLabel number = new JLabel(String.valueOf(value), SwingConstants.CENTER);
        number.setFont(number.getFont().deriveFont(Font.BOLD, 34f));
        JLabel name = new JLabel(title, SwingConstants.CENTER);
        for (JLabel label : new JLabel[] {number, name}) {
            label.setForeground(Color.WHITE);
            card.add(label);
        }
        parent.add(card);
    }
}
