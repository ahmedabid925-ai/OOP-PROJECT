import javax.swing.*;

public class PatientForm extends FormPanel<Patient> {
    private final JTextField name = new JTextField(20);
    private final JTextField age = new JTextField(5);
    private final RadioGroup<Gender> gender = new RadioGroup<>(Gender.values());
    private final JTextField phone = new JTextField(15);
    private final JTextField address = new JTextField(20);
    private final JComboBox<BloodGroup> blood = new JComboBox<>(BloodGroup.values());
    private final JTextField disease = new JTextField(20);

    PatientForm() {
        super("Patient Management", DataStore.patients, "P",
                "ID", "Name", "Age", "Gender", "Phone", "Address", "Blood", "Disease");
        addField("Full name", name);
        addField("Age", age);
        addField("Gender", gender);
        addField("Phone", phone);
        addField("Address", address);
        addField("Blood group", blood);
        addField("Disease", disease);
        refresh();
    }

    @Override
    Patient readForm(String id) {
        String patientName = required(name, "Name");
        int years = wholeNumber(age, "Age");
        if (years < 1 || years > 129) {
            throw new IllegalArgumentException("Age must be from 1 to 129.");
        }
        return new Patient(id, patientName, years, gender.getValue(), phone(phone),
                address.getText().trim(), (BloodGroup) blood.getSelectedItem(), disease.getText().trim());
    }

    @Override
    void fillForm(Patient p) {
        name.setText(p.name);
        age.setText(String.valueOf(p.age));
        gender.setValue(p.gender);
        phone.setText(p.phone);
        address.setText(p.address);
        blood.setSelectedItem(p.bloodGroup);
        disease.setText(p.disease);
    }

    @Override
    void clearForm() {
        for (JTextField box : new JTextField[] {name, age, phone, address, disease}) {
            box.setText("");
        }
        gender.setValue(Gender.Male);
        blood.setSelectedIndex(0);
    }

    @Override
    void afterDelete(Patient p) { // also remove this patient's appointments and bills
        DataStore.appointments.removeIf(a -> a.patientId.equals(p.getId()));
        DataStore.bills.removeIf(b -> b.patientId.equals(p.getId()));
    }
}
