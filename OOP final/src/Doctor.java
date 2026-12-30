public class Doctor extends Record {
    private static final long serialVersionUID = 1L;

    String name, qualification, phone, email, availableTime;
    Department department;

    Doctor(String id, String name, Department department, String qualification,
           String phone, String email, String availableTime) {
        super(id);
        this.name = name;
        this.department = department;
        this.qualification = qualification;
        this.phone = phone;
        this.email = email;
        this.availableTime = availableTime;
    }

    @Override
    public Object[] toRow() {
        return new Object[] {id, name, department, qualification, phone, email, availableTime};
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
