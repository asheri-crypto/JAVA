// Patient.java
// Represents a patient in CHIK Hospital.
public class Patient extends Person {
    // private field for patient symptoms
    private String symptoms;


    // Constructor to initialize a patient with name, age, id and symptoms
    public Patient(String name, int age, String id, String symptoms) {
        super(name, age, id); // call Person constructor
        this.symptoms = symptoms; // set the symptoms
    }

    // Getter for symptoms
    public String getSymptoms() {
        return symptoms; // return symptoms
    }

    // Setter for symptoms
    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms; // update symptoms
    }

    // Return role name
    @Override
    public String getRole() {
        return "Patient"; // this is a patient
    }

    // Print patient information
    @Override
    public void showInfo() {
        System.out.println("--- Patient Info ---"); // header
        System.out.println("Name: " + getName()); // print name
        System.out.println("Age: " + getAge()); // print age
        System.out.println("ID: " + getId()); // print id
        System.out.println("Symptoms: " + symptoms); // print symptoms
    }

    // Patient requests help (demonstrates a simple behavior)
    public void requestHelp() {
        System.out.println(getName() + " requests help for: " + symptoms);
    }
}
