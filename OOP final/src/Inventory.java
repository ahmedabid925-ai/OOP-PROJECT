import java.util.*;

/** Changes medicine stock when a bill is added, edited or deleted. */
public class Inventory {
    static void apply(List<BillItem> before, List<BillItem> after) {
        Map<String, Integer> change = new HashMap<>();
        for (BillItem i : before) change.merge(i.medicineId, -i.quantity, Integer::sum);
        for (BillItem i : after) change.merge(i.medicineId, i.quantity, Integer::sum);
        for (Medicine m : DataStore.medicines) { // check everything before changing anything
            int needed = change.getOrDefault(m.getId(), 0);
            if (needed > 0 && needed > m.quantity) {
                throw new IllegalArgumentException("Not enough stock of " + m.name);
            }
        }
        for (Medicine m : DataStore.medicines) {
            m.quantity -= change.getOrDefault(m.getId(), 0);
        }
    }
}
