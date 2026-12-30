import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

/** Stops double booking. Every appointment takes 30 minutes. */
public class Slots {
    static LocalTime parse(String text) {
        String clean = text.trim().toUpperCase(Locale.US).replaceAll("\\s*([AP]M)$", " $1");
        try {
            return LocalTime.parse(clean, DateTimeFormatter.ofPattern("h:mm a", Locale.US));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Enter the time like 10:30 AM.");
        }
    }

    static void check(Appointment n) {
        LocalTime time = parse(n.time);
        if (n.status == AppointmentStatus.Cancelled) return;
        for (Appointment a : DataStore.appointments) {
            boolean samePerson = a.doctorId.equals(n.doctorId) || a.patientId.equals(n.patientId);
            if (a.getId().equals(n.getId()) || a.status == AppointmentStatus.Cancelled
                    || !a.date.equals(n.date) || !samePerson) continue;
            if (Math.abs(Duration.between(time, parse(a.time)).toMinutes()) < 30) {
                throw new IllegalArgumentException("Clashes with appointment " + a.getId());
            }
        }
    }
}
