public class Appointment extends Record {
    private static final long serialVersionUID = 1L;

    String patientId, doctorId, time; // IDs link to a patient and a doctor
    Date date;
    AppointmentStatus status;

    Appointment(String id, String patientId, String doctorId, Date date,
                String time, AppointmentStatus status) {
        super(id);
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
        this.status = status;
    }

    @Override
    public Object[] toRow() {
        return new Object[] {id, patientId, doctorId, date, time, status};
    }
}
