# Hospital Management System (Java Swing)

A desktop app for patients, doctors, appointments, medicines and billing.
Needs JDK 17 or newer. No database and no extra libraries.

## Run
    javac -d out src/*.java
    java -cp out Main

Login: `admin` / `admin123` (change it under Forms > Users). Sample records are added on the first run.

## Requirements covered
| Requirement | Where |
|---|---|
| At least three GUI forms | `PatientForm`, `DoctorForm`, `AppointmentForm`, `MedicineForm`, `BillingForm` |
| Date class | `Date.java` |
| Enum classes | `Gender`, `BloodGroup`, `Department`, `AppointmentStatus`, `PaymentStatus` |
| Date picker | `DatePicker.java` (appointments, billing) |
| Radio buttons for enums | `RadioGroup.java` (gender, appointment status, payment status) |
| JTable | `FormPanel.java`, `ReportsPanel.java` |
| Menu | `MainFrame.java` |
| Three files with object serialization | `DataStore.java`: `patients.dat`, `doctors.dat`, `hospital.dat` |

`hospital.dat` holds appointments, medicines and bills.

Colours and styling are in `Theme.java`.

## Class design
`Record` is the parent of all data classes. `FormPanel` is the parent of all forms.

## Extra features
- No double booking: a doctor or patient cannot have two appointments within 30 minutes.
- Medicines added to a bill are deducted from stock.
- Roles: Admin (everything), Doctor (patients, appointments, medicines, reports), Receptionist (patients, appointments, billing, reports).
- Passwords are stored as salted PBKDF2 hashes.

## Tests
    javac -d out src/*.java test/Tests.java
    java -cp out Tests
