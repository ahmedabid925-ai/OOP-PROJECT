import java.io.Serializable;

/** Parent of everything we save. Every record has an ID. */
public abstract class Record implements Serializable {
    private static final long serialVersionUID = 1L;

    protected final String id;

    protected Record(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    /** The values shown in one row of the table. */
    public abstract Object[] toRow();
}
