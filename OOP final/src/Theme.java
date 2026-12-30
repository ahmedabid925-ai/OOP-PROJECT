import java.awt.*;
import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;

/** All colours and styling in one place. Change them here to restyle the app. */
public class Theme {
    static final Color DARK = new Color(10, 74, 70);
    static final Color TEAL = new Color(14, 107, 101);
    static final Color ORANGE = new Color(232, 115, 74);
    static final Color GREEN = new Color(46, 158, 104);
    static final Color RED = new Color(214, 69, 69);
    static final Color PURPLE = new Color(106, 76, 147);
    static final Color BACKGROUND = new Color(246, 244, 239);

    /** Call once, before any window is created. */
    static void install() {
        FontUIResource font = new FontUIResource("SansSerif", Font.PLAIN, 14);
        for (Object key : UIManager.getLookAndFeelDefaults().keySet().toArray()) {
            if (key.toString().endsWith(".font")) {
                UIManager.put(key, font);
            }
        }
        for (String name : new String[] {"Panel", "OptionPane", "RadioButton", "Viewport"}) {
            UIManager.put(name + ".background", BACKGROUND);
        }
    }

    static JButton button(String text, Color color, Runnable action) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI()); // flat button that shows our colour on every computer
        b.setOpaque(true);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> action.run());
        return b;
    }

    static JLabel title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(label.getFont().deriveFont(Font.BOLD, 24f));
        label.setForeground(DARK);
        return label;
    }

    /** Taller rows, teal heading and striped rows. */
    static void style(JTable table) {
        table.setRowHeight(30);
        table.setShowVerticalLines(false);
        table.setSelectionBackground(ORANGE);
        table.setSelectionForeground(Color.WHITE);
        DefaultTableCellRenderer head = new DefaultTableCellRenderer();
        head.setBackground(DARK);
        head.setForeground(Color.WHITE);
        head.setBorder(BorderFactory.createEmptyBorder(8, 6, 8, 6));
        table.getTableHeader().setDefaultRenderer(head);
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean selected, boolean focus, int row, int column) {
                super.getTableCellRendererComponent(t, value, selected, focus, row, column);
                if (!selected) {
                    setBackground(row % 2 == 0 ? Color.WHITE : new Color(232, 241, 239));
                }
                return this;
            }
        });
    }
}
