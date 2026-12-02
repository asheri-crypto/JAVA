// MedicalDuties.java
// Simple interface to describe medical duty behavior in the hospital.
public interface MedicalDuties {
    // Method to attend a patient; implementations decide what to do
    void attendPatient(Patient p);
}
