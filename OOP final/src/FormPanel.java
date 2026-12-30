import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 * The layout shared by all record forms: fields, buttons, search and a JTable.
 * Each form only supplies its fields and how to read, show and clear them.
 */
public abstract class FormPanel<T extends Record> extends JPanel {
    private final ArrayList<T> list;
    private final String prefix;
    private final JPanel fields = new JPanel(new GridBagLayout());
    private final DefaultTableModel model;
    private final JTable table;
    private final JTextField search = new JTextField(15);
    private int row = 0;

    FormPanel(String title, ArrayList<T> list, String prefix, String... columns) {
        super(new BorderLayout(10, 10));
        this.list = list;
        this.prefix = prefix;
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        table = new JTable(model);
        table.setRowSorter(new TableRowSorter<>(model)); // sorting and searching
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            T record = selected();
            if (record != null && !e.getValueIsAdjusting()) {
                fillForm(record);
            }
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(Theme.button("Add", Theme.GREEN, this::addRecord));
        buttons.add(Theme.button("Update", Theme.TEAL, this::updateRecord));
        buttons.add(Theme.button("Delete", Theme.RED, this::deleteRecord));
        buttons.add(Theme.button("Clear", Theme.ORANGE, this::reset));
        buttons.add(new JLabel("   Search:"));
        buttons.add(search);
        search.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                filter();
            }
        });

        Theme.style(table);
        JPanel top = new JPanel(new BorderLayout());
        top.add(Theme.title(title), BorderLayout.NORTH);
        fields.setBorder(BorderFactory.createTitledBorder("Details"));
        top.add(fields, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    // ---------- Each form must write these three ----------
    /** Build a record from the form. Throw IllegalArgumentException if input is wrong. */
    abstract T readForm(String id);
    abstract void fillForm(T record);
    abstract void clearForm();

    /** Extra work when a record is deleted (used by patients and doctors). */
    void afterDelete(T record) { }

    /** Extra work before a record is saved. "old" is null when adding. */
    void beforeSave(T old, T fresh) { }

    /** Throw IllegalArgumentException to block a delete. */
    void beforeDelete(T record) { }

    // ---------- Shared code ----------
    void addField(String label, JComponent input) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row++;
        c.insets = new Insets(3, 5, 3, 5);
        c.anchor = GridBagConstraints.WEST;
        fields.add(new JLabel(label), c);
        c.gridx = 1;
        c.weightx = 1;
        fields.add(input, c);
    }

    void refresh() {
        model.setRowCount(0);
        for (T record : list) {
            model.addRow(record.toRow());
        }
    }

    private void filter() {
        String text = Pattern.quote(search.getText().trim());
        ((TableRowSorter<?>) table.getRowSorter()).setRowFilter(RowFilter.regexFilter("(?i)" + text));
    }

    private T selected() {
        int viewRow = table.getSelectedRow();
        return viewRow < 0 ? null : list.get(table.convertRowIndexToModel(viewRow));
    }

    private void reset() {
        table.clearSelection();
        clearForm();
    }

    void addRecord() {
        try {
            T fresh = readForm(DataStore.nextId(list, prefix));
            beforeSave(null, fresh);
            list.add(fresh);
            saveAndRefresh();
        } catch (IllegalArgumentException e) {
            message(e.getMessage());
        }
    }

    void updateRecord() {
        T old = selected();
        if (old == null) {
            message("Please select a record from the table first.");
            return;
        }
        try {
            T fresh = readForm(old.getId());
            beforeSave(old, fresh);
            list.set(list.indexOf(old), fresh);
            saveAndRefresh();
        } catch (IllegalArgumentException e) {
            message(e.getMessage());
        }
    }

    private void deleteRecord() {
        T record = selected();
        if (record == null) {
            message("Please select a record from the table first.");
        } else if (JOptionPane.showConfirmDialog(this, "Delete " + record.getId() + "?",
                "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                beforeDelete(record);
                list.remove(record);
                afterDelete(record);
                saveAndRefresh();
            } catch (IllegalArgumentException e) {
                message(e.getMessage());
            }
        }
    }

    private void saveAndRefresh() {
        try {
            DataStore.save();
        } catch (IOException e) {
            message("Could not save: " + e.getMessage());
        }
        refresh();
        reset();
    }

    private void message(String text) {
        JOptionPane.showMessageDialog(this, text);
    }

    // ---------- Input checks ----------
    static String required(JTextField box, String name) {
        String value = box.getText().trim();
        if (value.isEmpty()) {
            throw new IllegalArgumentException(name + " is required.");
        }
        return value;
    }

    static String phone(JTextField box) {
        String value = box.getText().trim();
        if (!value.matches("\\d{7,15}")) {
            throw new IllegalArgumentException("Phone number must be 7-15 digits.");
        }
        return value;
    }

    static double number(JTextField box, String name) {
        try {
            double value = Double.parseDouble(box.getText().trim());
            if (value >= 0 && Double.isFinite(value)) {
                return value;
            }
        } catch (NumberFormatException e) {
            // handled by the line below
        }
        throw new IllegalArgumentException(name + " must be a number (0 or more).");
    }

    static int wholeNumber(JTextField box, String name) {
        String value = box.getText().trim();
        if (!value.matches("\\d{1,9}")) {
            throw new IllegalArgumentException(name + " must be a whole number.");
        }
        return Integer.parseInt(value);
    }

    /** Selects the dropdown item whose ID matches. */
    static <R extends Record> void select(JComboBox<R> box, String id) {
        for (int i = 0; i < box.getItemCount(); i++) {
            if (box.getItemAt(i).getId().equals(id)) {
                box.setSelectedIndex(i);
            }
        }
    }
}
