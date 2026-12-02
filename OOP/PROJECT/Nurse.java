// Nurse.java
// Nurse is a specialized Worker with nurse-specific behavior.
public class Nurse extends Worker {
    // private field for ward or unit
    private String ward;

    // Constructor to initialize a nurse
    public Nurse(String name, int age, String id, String ward) {
        super(name, age, id, "Nurse"); // call Worker constructor with position Nurse
        this.ward = ward; // set ward
    }

    // Getter for ward
    public String getWard() {
        return ward; // return ward
    }

    // Setter for ward
    public void setWard(String ward) {
        this.ward = ward; // update ward
    }

    // Override attendPatient to show nurse-specific support
    @Override
    public void attendPatient(Patient p) {
        System.out.println("Nurse " + getName() + " from ward " + ward + " assists " + p.getName());
    }

    // Override work to show nurse's task
    @Override
    public void work() {
        System.out.println("Nurse " + getName() + " is caring for patients in " + ward + ".");
    }
}
