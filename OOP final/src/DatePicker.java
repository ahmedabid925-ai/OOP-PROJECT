import java.awt.*;
import java.time.YearMonth;
import java.time.LocalDate;
import javax.swing.*;

/** A date box with a button that opens a small calendar. */
public class DatePicker extends JPanel {
    private final JTextField text = new JTextField(10);
    private Date date;

    public DatePicker() {
        super(new FlowLayout(FlowLayout.LEFT, 0, 0));
        text.setEditable(false); // the user must pick, so the date is always valid
        JButton button = new JButton("Pick...");
        button.addActionListener(e -> openCalendar());
        add(text);
        add(button);
        setDate(Date.today());
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date newDate) {
        date = newDate;
        text.setText(date.toString());
    }

    private void openCalendar() {
        JDialog dialog = new JDialog(SwingUtilities.getWindowAncestor(this), "Pick a date",
                Dialog.ModalityType.APPLICATION_MODAL);
        YearMonth[] shown = {YearMonth.of(date.getYear(), date.getMonth())};
        drawMonth(dialog, shown);
        dialog.setSize(380, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void drawMonth(JDialog dialog, YearMonth[] shown) {
        JPanel top = new JPanel(new BorderLayout());
        JButton previous = new JButton("<");
        JButton next = new JButton(">");
        previous.addActionListener(e -> { shown[0] = shown[0].minusMonths(1); drawMonth(dialog, shown); });
        next.addActionListener(e -> { shown[0] = shown[0].plusMonths(1); drawMonth(dialog, shown); });
        top.add(previous, BorderLayout.WEST);
        top.add(new JLabel(shown[0].getMonth() + " " + shown[0].getYear(), SwingConstants.CENTER));
        top.add(next, BorderLayout.EAST);

        JPanel days = new JPanel(new GridLayout(0, 7)); // 7 columns, one per weekday
        for (String name : new String[] {"Mo", "Tu", "We", "Th", "Fr", "Sa", "Su"}) {
            days.add(new JLabel(name, SwingConstants.CENTER));
        }
        LocalDate first = shown[0].atDay(1);
        for (int i = 1; i < first.getDayOfWeek().getValue(); i++) {
            days.add(new JLabel()); // empty cells before the 1st
        }
        for (int day = 1; day <= shown[0].lengthOfMonth(); day++) {
            Date value = new Date(day, shown[0].getMonthValue(), shown[0].getYear());
            JButton button = new JButton(String.valueOf(day));
            button.setMargin(new Insets(0, 0, 0, 0));
            button.addActionListener(e -> { setDate(value); dialog.dispose(); });
            days.add(button);
        }

        dialog.getContentPane().removeAll();
        dialog.add(top, BorderLayout.NORTH);
        dialog.add(days, BorderLayout.CENTER);
        dialog.revalidate();
        dialog.repaint();
    }
}
