import javax.swing.*;

public class MedicineForm extends FormPanel<Medicine> {
    private final JTextField name = new JTextField(20);
    private final JTextField company = new JTextField(20);
    private final JTextField price = new JTextField(10);
    private final JTextField quantity = new JTextField(10);

    MedicineForm() {
        super("Medicine Inventory", DataStore.medicines, "M",
                "ID", "Medicine", "Company", "Price", "Quantity");
        addField("Medicine name", name);
        addField("Company", company);
        addField("Price", price);
        addField("Quantity", quantity);
        refresh();
    }

    @Override
    Medicine readForm(String id) {
        return new Medicine(id, required(name, "Medicine name"), company.getText().trim(),
                number(price, "Price"), wholeNumber(quantity, "Quantity"));
    }

    @Override
    void fillForm(Medicine m) {
        name.setText(m.name);
        company.setText(m.company);
        price.setText(String.valueOf(m.price));
        quantity.setText(String.valueOf(m.quantity));
    }

    @Override
    void beforeDelete(Medicine m) {
        if (DataStore.bills.stream().flatMap(b -> b.items().stream())
                .anyMatch(i -> i.medicineId.equals(m.getId()))) {
            throw new IllegalArgumentException("This medicine is on a bill, so it cannot be deleted.");
        }
    }

    @Override
    void clearForm() {
        for (JTextField box : new JTextField[] {name, company, price, quantity}) {
            box.setText("");
        }
    }
}
