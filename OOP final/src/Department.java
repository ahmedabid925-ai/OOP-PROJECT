public enum Department {
    Cardiology, Neurology, Orthopedics, Pediatrics, General_Medicine, Dermatology, ENT, Gynecology;

    @Override
    public String toString() {
        return name().replace('_', ' ');
    }
}
