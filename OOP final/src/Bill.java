public class Bill extends Record {
    private static final long serialVersionUID = 1L;

    String patientId;
    double amount;
    PaymentStatus status;
    Date date;
    private java.util.ArrayList<BillItem> items; // null in bills saved by the old version

    java.util.List<BillItem> items() {
        return items == null ? java.util.List.of() : items;
    }

    void setItems(java.util.List<BillItem> list) {
        items = new java.util.ArrayList<>(list);
    }

    double itemsTotal() {
        return items().stream().mapToDouble(i -> i.price * i.quantity).sum();
    }

    Bill(String id, String patientId, double amount, PaymentStatus status, Date date) {
        super(id);
        this.patientId = patientId;
        this.amount = amount;
        this.status = status;
        this.date = date;
    }

    @Override
    public Object[] toRow() {
        return new Object[] {id, patientId, String.format("%.2f", amount), status, date};
    }
}
