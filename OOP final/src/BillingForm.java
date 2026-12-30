import java.util.Vector;
import javax.swing.*;

public class BillingForm extends FormPanel<Bill> {
    private final JComboBox<Patient> patient = new JComboBox<>(new Vector<>(DataStore.patients));
    private final JTextField amount = new JTextField(10);
    private final RadioGroup<PaymentStatus> status = new RadioGroup<>(PaymentStatus.values());
    private final DatePicker date = new DatePicker();

    private final java.util.ArrayList<BillItem> items = new java.util.ArrayList<>();
    private final JComboBox<Medicine> medicine = new JComboBox<>(new Vector<>(DataStore.medicines));
    private final JSpinner quantity = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
    private final JLabel chosen = new JLabel();

    BillingForm() {
        super("Billing", DataStore.bills, "B", "ID", "Patient", "Amount", "Status", "Date");
        addField("Patient", patient);
        addField("Other charges", amount);
        addField("Medicine", medicine);
        addField("Quantity", quantity);
        JPanel itemButtons = new JPanel();
        itemButtons.add(Theme.button("Add medicine", Theme.TEAL, this::addItem));
        itemButtons.add(Theme.button("Remove all", Theme.RED, () -> { items.clear(); showItems(); }));
        addField("", itemButtons);
        addField("Medicines on bill", chosen);
        addField("Payment status", status);
        addField("Bill date", date);
        clearForm();
        refresh();
    }

    private void addItem() {
        Medicine m = (Medicine) medicine.getSelectedItem();
        if (m != null) {
            items.add(new BillItem(m, (Integer) quantity.getValue()));
            showItems();
        }
    }

    private void showItems() {
        chosen.setText(items.isEmpty() ? "None" : String.join(", ",
                items.stream().map(i -> i.name + " x" + i.quantity).toList()));
    }

    @Override
    void beforeSave(Bill old, Bill fresh) {
        Inventory.apply(old == null ? java.util.List.of() : old.items(), fresh.items());
    }

    @Override
    void afterDelete(Bill b) {
        Inventory.apply(b.items(), java.util.List.of()); // return the stock
    }

    @Override
    Bill readForm(String id) {
        Patient p = (Patient) patient.getSelectedItem();
        if (p == null) {
            throw new IllegalArgumentException("Please select a patient.");
        }
        Bill bill = new Bill(id, p.getId(), number(amount, "Other charges"), status.getValue(), date.getDate());
        bill.setItems(items);
        bill.amount += bill.itemsTotal(); // total = other charges + medicines
        return bill;
    }

    @Override
    void fillForm(Bill b) {
        select(patient, b.patientId);
        items.clear();
        items.addAll(b.items());
        showItems();
        amount.setText(String.format(java.util.Locale.US, "%.2f", b.amount - b.itemsTotal()));
        status.setValue(b.status);
        date.setDate(b.date);
    }

    @Override
    void clearForm() {
        patient.setSelectedIndex(-1);
        amount.setText("");
        items.clear();
        showItems();
        status.setValue(PaymentStatus.Paid);
        date.setDate(Date.today());
    }
}
