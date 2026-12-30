import java.util.Vector;
import javax.swing.*;

public class AppointmentForm extends FormPanel<Appointment> {
    private final JComboBox<Patient> patient = new JComboBox<>(new Vector<>(DataStore.patients));
    private final JComboBox<Doctor> doctor = new JComboBox<>(new Vector<>(DataStore.doctors));
    private final DatePicker date = new DatePicker();
    private final JTextField time = new JTextField(10);
    private final RadioGroup<AppointmentStatus> status = new RadioGroup<>(AppointmentStatus.values());

    AppointmentForm() {
        super("Appointment Scheduling", DataStore.appointments, "A",
                "ID", "Patient", "Doctor", "Date", "Time", "Status");
        addField("Patient", patient);
        addField("Doctor", doctor);
        addField("Date", date);
        addField("Time (e.g. 10:30 AM)", time);
        addField("Status", status);
        clearForm();
        refresh();
    }

    @Override
    Appointment readForm(String id) {
        Patient p = (Patient) patient.getSelectedItem();
        Doctor d = (Doctor) doctor.getSelectedItem();
        if (p == null || d == null) {
            throw new IllegalArgumentException("Please select a patient and a doctor.");
        }
        Appointment result = new Appointment(id, p.getId(), d.getId(), date.getDate(),
                required(time, "Time"), status.getValue());
        Slots.check(result);
        return result;
    }

    @Override
    void fillForm(Appointment a) {
        select(patient, a.patientId);
        select(doctor, a.doctorId);
        date.setDate(a.date);
        time.setText(a.time);
        status.setValue(a.status);
    }

    @Override
    void clearForm() {
        patient.setSelectedIndex(-1); // nothing selected
        doctor.setSelectedIndex(-1);
        date.setDate(Date.today());
        time.setText("");
        status.setValue(AppointmentStatus.Scheduled);
    }
}
