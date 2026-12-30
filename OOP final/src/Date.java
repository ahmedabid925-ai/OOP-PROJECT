import java.io.Serializable;
import java.time.LocalDate;

/** Our own Date class: day, month and year. */
public class Date implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int day;
    private final int month;
    private final int year;

    public Date(int day, int month, int year) {
        LocalDate.of(year, month, day); // throws an error for dates like 30 February
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public static Date today() {
        LocalDate now = LocalDate.now();
        return new Date(now.getDayOfMonth(), now.getMonthValue(), now.getYear());
    }

    /** Returns a new date some days after (or before, if negative) this one. */
    public Date plusDays(int days) {
        LocalDate d = LocalDate.of(year, month, day).plusDays(days);
        return new Date(d.getDayOfMonth(), d.getMonthValue(), d.getYear());
    }

    public int getDay() { return day; }
    public int getMonth() { return month; }
    public int getYear() { return year; }

    @Override
    public boolean equals(Object other) {
        return other instanceof Date && toString().equals(other.toString());
    }

    @Override
    public int hashCode() {
        return toString().hashCode();
    }

    @Override
    public String toString() {
        return String.format("%04d-%02d-%02d", year, month, day);
    }
}
