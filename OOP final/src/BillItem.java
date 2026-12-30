import java.io.Serializable;

/** One medicine on a bill, with the price at the time of sale. */
public class BillItem implements Serializable {
    private static final long serialVersionUID = 1L;
    final String medicineId, name;
    final int quantity;
    final double price;

    BillItem(Medicine m, int quantity) {
        this.medicineId = m.getId();
        this.name = m.name;
        this.price = m.price;
        this.quantity = quantity;
    }
}
