/** Simple tests. They change data in memory only and save nothing. */
public class Tests {
    static int failed = 0;

    static void check(boolean ok, String name) {
        System.out.println((ok ? "PASS " : "FAIL ") + name);
        if (!ok) failed++;
    }

    static boolean rejected(Runnable action) {
        try { action.run(); return false; }
        catch (IllegalArgumentException e) { return true; }
    }

    static Appointment at(String id, String time) {
        return new Appointment(id, "P0001", "D0001", Date.today(), time, AppointmentStatus.Scheduled);
    }

    public static void main(String[] args) {
        DataStore.appointments.add(at("A0001", "10:00 AM"));
        check(rejected(() -> Slots.check(at("A0002", "10:15am"))), "clash is blocked");
        check(!rejected(() -> Slots.check(at("A0002", "10:30 AM"))), "next slot is free");
        check(!rejected(() -> Slots.check(at("A0001", "10:00 AM"))), "editing does not clash with itself");

        Medicine m = new Medicine("M0001", "Test", "", 2, 10);
        DataStore.medicines.add(m);
        var four = java.util.List.of(new BillItem(m, 4));
        Inventory.apply(java.util.List.of(), four);
        check(m.quantity == 6, "stock is deducted");
        check(rejected(() -> Inventory.apply(four, java.util.List.of(new BillItem(m, 11)))), "no overselling");
        Inventory.apply(four, java.util.List.of());
        check(m.quantity == 10, "stock is returned");

        User u = new User("U0001", "a", "secret1", Role.ADMIN);
        check(u.matches("secret1") && !u.matches("wrong"), "password check");
        check(DataStore.nextId(DataStore.medicines, "M").equals("M0002"), "next ID");
        System.exit(failed == 0 ? 0 : 1);
    }
}
