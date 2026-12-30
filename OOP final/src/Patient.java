public class Patient extends Record {
    private static final long serialVersionUID = 1L;

    String name, phone, address, disease;
    int age;
    Gender gender;
    BloodGroup bloodGroup;

    Patient(String id, String name, int age, Gender gender, String phone,
            String address, BloodGroup bloodGroup, String disease) {
        super(id);
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.bloodGroup = bloodGroup;
        this.disease = disease;
    }

    @Override
    public Object[] toRow() {
        return new Object[] {id, name, age, gender, phone, address, bloodGroup, disease};
    }

    @Override
    public String toString() { // text shown in dropdowns
        return id + " - " + name;
    }
}
