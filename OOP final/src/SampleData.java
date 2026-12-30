/** Demo records, added only on the first run. */
public class SampleData {
    static void add() {
        Date today = Date.today();
        DataStore.patients.add(new Patient("P0001", "Ravi Kumar", 34, Gender.Male,
                "9876543210", "Sylhet, Bangladesh", BloodGroup.B_POSITIVE, "Fever"));
        DataStore.patients.add(new Patient("P0002", "Sadia Islam", 28, Gender.Female,
                "9876543211", "Dhaka, Bangladesh", BloodGroup.A_POSITIVE, "Migraine"));
        DataStore.patients.add(new Patient("P0003", "Tanvir Ahmed", 45, Gender.Male,
                "9876543212", "Chittagong, Bangladesh", BloodGroup.O_NEGATIVE, "Diabetes"));
        DataStore.patients.add(new Patient("P0004", "Nusrat Jahan", 19, Gender.Female,
                "9876543213", "Sylhet, Bangladesh", BloodGroup.AB_POSITIVE, "Asthma"));
        DataStore.patients.add(new Patient("P0005", "Mahin Chowdhury", 52, Gender.Male,
                "9876543214", "Rajshahi, Bangladesh", BloodGroup.O_POSITIVE, "Hypertension"));
        DataStore.patients.add(new Patient("P0006", "Farzana Akter", 37, Gender.Female,
                "9876543215", "Khulna, Bangladesh", BloodGroup.B_NEGATIVE, "Fracture"));
        DataStore.doctors.add(new Doctor("D0001", "Dr. Anita Sharma", Department.Cardiology,
                "MD Cardiology", "9876500001", "anita@medicare.com", "10:00 AM - 2:00 PM"));
        DataStore.doctors.add(new Doctor("D0002", "Dr. Kamal Hasan", Department.General_Medicine,
                "MBBS, MD", "9876500002", "kamal@medicare.com", "9:00 AM - 1:00 PM"));
        DataStore.doctors.add(new Doctor("D0003", "Dr. Priya Das", Department.Neurology,
                "MD Neurology", "9876500003", "priya@medicare.com", "2:00 PM - 6:00 PM"));
        DataStore.doctors.add(new Doctor("D0004", "Dr. Imran Chowdhury", Department.Orthopedics,
                "MS Orthopedics", "9876500004", "imran@medicare.com", "11:00 AM - 3:00 PM"));
        DataStore.appointments.add(new Appointment("A0001", "P0001", "D0002",
                today, "10:30 AM", AppointmentStatus.Scheduled));
        DataStore.appointments.add(new Appointment("A0002", "P0002", "D0003",
                today, "3:00 PM", AppointmentStatus.Scheduled));
        DataStore.appointments.add(new Appointment("A0003", "P0003", "D0002",
                today.plusDays(-2), "9:30 AM", AppointmentStatus.Completed));
        DataStore.appointments.add(new Appointment("A0004", "P0004", "D0002",
                today.plusDays(-1), "11:00 AM", AppointmentStatus.Completed));
        DataStore.appointments.add(new Appointment("A0005", "P0005", "D0001",
                today, "10:00 AM", AppointmentStatus.Scheduled));
        DataStore.appointments.add(new Appointment("A0006", "P0006", "D0004",
                today.plusDays(1), "1:30 PM", AppointmentStatus.Scheduled));
        DataStore.medicines.add(new Medicine("M0001", "Paracetamol 500mg", "Square Pharma", 2.50, 500));
        DataStore.medicines.add(new Medicine("M0002", "Amoxicillin 250mg", "Beximco Pharma", 5.00, 300));
        DataStore.medicines.add(new Medicine("M0003", "Cetirizine 10mg", "Incepta Pharma", 1.80, 400));
        DataStore.medicines.add(new Medicine("M0004", "Metformin 500mg", "ACI Limited", 3.20, 250));
        DataStore.medicines.add(new Medicine("M0005", "Ibuprofen 400mg", "Square Pharma", 2.90, 350));
        DataStore.bills.add(new Bill("B0001", "P0003", 850.00, PaymentStatus.Paid, today.plusDays(-2)));
        DataStore.bills.add(new Bill("B0002", "P0004", 450.00, PaymentStatus.Paid, today.plusDays(-1)));
        DataStore.bills.add(new Bill("B0003", "P0001", 600.00, PaymentStatus.Unpaid, today));
        DataStore.bills.add(new Bill("B0004", "P0002", 1200.00, PaymentStatus.Pending, today));
        DataStore.bills.add(new Bill("B0005", "P0005", 950.00, PaymentStatus.Unpaid, today));
    }
}
