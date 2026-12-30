public class Medicine extends Record {
    private static final long serialVersionUID = 1L;

    String name, company;
    double price;
    int quantity;

    Medicine(String id, String name, String company, double price, int quantity) {
        super(id);
        this.name = name;
        this.company = company;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }

    @Override
    public Object[] toRow() {
        return new Object[] {id, name, company, String.format("%.2f", price), quantity};
    }
}
