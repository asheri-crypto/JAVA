// Doctor.java
// Doctor is a specialized Worker with a medical specialty.
public class Doctor extends Worker {
    // private field for doctor's specialty
    private String specialty;

    // Constructor to initialize a doctor
    public Doctor(String name, int age, String id, String specialty) {
        super(name, age, id, "Doctor"); // call Worker constructor with position Doctor
        this.specialty = specialty; // set specialty
    }

    // Getter for specialty
    public String getSpecialty() {
        return specialty; // return specialty
    }

    // Setter for specialty
    public void setSpecialty(String specialty) {
        this.specialty = specialty; // update specialty
    }

    // Override attendPatient to show a doctor-specific message
    @Override
    public void attendPatient(Patient p) {
        System.out.println("Dr. " + getName() + " (" + specialty + ") examines " + p.getName());
    }

    // Overloaded attendPatient with a diagnosis string (polymorphism through overloading)
    public void attendPatient(Patient p, String diagnosis) {
        System.out.println("Dr. " + getName() + " diagnoses " + p.getName() + " with: " + diagnosis);
    }

    // Override work to show doctor's task
    @Override
    public void work() {
        System.out.println("Dr. " + getName() + " is seeing patients.");
    }
}
