import javax.swing.*;

public class DoctorForm extends FormPanel<Doctor> {
    private final JTextField name = new JTextField(20);
    private final JComboBox<Department> department = new JComboBox<>(Department.values());
    private final JTextField qualification = new JTextField(20);
    private final JTextField phone = new JTextField(15);
    private final JTextField email = new JTextField(20);
    private final JTextField time = new JTextField(20);

    DoctorForm() {
        super("Doctor Management", DataStore.doctors, "D",
                "ID", "Name", "Department", "Qualification", "Phone", "Email", "Available");
        addField("Full name", name);
        addField("Department", department);
        addField("Qualification", qualification);
        addField("Phone", phone);
        addField("Email", email);
        addField("Available time", time);
        refresh();
    }

    @Override
    Doctor readForm(String id) {
        String doctorName = required(name, "Name");
        String mail = email.getText().trim();
        if (!mail.isEmpty() && !mail.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        return new Doctor(id, doctorName, (Department) department.getSelectedItem(),
                qualification.getText().trim(), phone(phone), mail, time.getText().trim());
    }

    @Override
    void fillForm(Doctor d) {
        name.setText(d.name);
        department.setSelectedItem(d.department);
        qualification.setText(d.qualification);
        phone.setText(d.phone);
        email.setText(d.email);
        time.setText(d.availableTime);
    }

    @Override
    void clearForm() {
        for (JTextField box : new JTextField[] {name, qualification, phone, email, time}) {
            box.setText("");
        }
        department.setSelectedIndex(0);
    }

    @Override
    void afterDelete(Doctor d) {
        DataStore.appointments.removeIf(a -> a.doctorId.equals(d.getId()));
    }
}
