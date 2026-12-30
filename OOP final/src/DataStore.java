import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Keeps all records in memory and saves them in three files
 * using object serialization:
 *   data/patients.dat  - patients
 *   data/doctors.dat   - doctors
 *   data/hospital.dat  - appointments, medicines and bills
 */
public class DataStore {
    static final String[] FILES = {"patients.dat", "doctors.dat", "hospital.dat"};
    static final Path DATA = Paths.get("data");
    static final Path BACKUP = Paths.get("backup");

    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static ArrayList<Medicine> medicines = new ArrayList<>();
    static ArrayList<Bill> bills = new ArrayList<>();
    static ArrayList<User> users = new ArrayList<>();

    @SuppressWarnings("unchecked")
    static void load() throws IOException, ClassNotFoundException {
        if (Files.notExists(DATA.resolve(FILES[0]))) { // first run
            SampleData.add();
            addDefaultAdmin();
            save();
            return;
        }
        patients = (ArrayList<Patient>) read(FILES[0]);
        doctors = (ArrayList<Doctor>) read(FILES[1]);
        // hospital.dat holds three lists, one inside another list
        List<Object> others = (List<Object>) read(FILES[2]);
        appointments = (ArrayList<Appointment>) others.get(0);
        medicines = (ArrayList<Medicine>) others.get(1);
        bills = (ArrayList<Bill>) others.get(2);
        if (others.size() > 3) users = (ArrayList<User>) others.get(3);
        addDefaultAdmin();
    }

    static void save() throws IOException {
        Files.createDirectories(DATA);
        write(FILES[0], patients);
        write(FILES[1], doctors);
        ArrayList<Object> others = new ArrayList<>();
        others.add(appointments);
        others.add(medicines);
        others.add(bills);
        others.add(users);
        write(FILES[2], others);
    }

    private static void addDefaultAdmin() {
        if (users.isEmpty()) users.add(new User("U0001", "admin", "admin123", Role.ADMIN));
    }

    private static Object read(String file) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(DATA.resolve(file)))) {
            return in.readObject();
        }
    }

    private static void write(String file, Object data) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(DATA.resolve(file)))) {
            out.writeObject(data);
        }
    }

    /** Makes the next ID, for example P0006 -> P0007. */
    static String nextId(List<? extends Record> list, String prefix) {
        int highest = 0;
        for (Record r : list) {
            highest = Math.max(highest, Integer.parseInt(r.getId().substring(prefix.length())));
        }
        return String.format("%s%04d", prefix, highest + 1);
    }

    static void backup() throws IOException {
        copy(DATA, BACKUP);
    }

    static void restore() throws IOException, ClassNotFoundException {
        for (String file : FILES) {
            if (Files.notExists(BACKUP.resolve(file))) {
                throw new IOException("No complete backup found.");
            }
        }
        copy(BACKUP, DATA);
        load();
    }

    private static void copy(Path from, Path to) throws IOException {
        Files.createDirectories(to);
        for (String file : FILES) {
            Files.copy(from.resolve(file), to.resolve(file), StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
