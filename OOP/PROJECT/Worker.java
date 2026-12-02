// Worker.java
// General hospital worker class that can perform medical duties.
public class Worker extends Person implements MedicalDuties {
    // private field for the worker's position (e.g., Doctor, Nurse)
    private String position;

    // Constructor to initialize a worker
    public Worker(String name, int age, String id, String position) {
        super(name, age, id); // call Person constructor
        this.position = position; // set the position
    }

    // Getter for position
    public String getPosition() {
        return position; // return the position
    }

    // Setter for position
    public void setPosition(String position) {
        this.position = position; // update the position
    }

    // Return role name (uses position)
    @Override
    public String getRole() {
        return position; // role equals position
    }

    // Print worker information
    @Override
    public void showInfo() {
        System.out.println("--- Worker Info ---"); // header
        System.out.println("Name: " + getName()); // print name
        System.out.println("Age: " + getAge()); // print age
        System.out.println("ID: " + getId()); // print id
        System.out.println("Position: " + position); // print position
    }

    // Default implementation of attending a patient
    @Override
    public void attendPatient(Patient p) {
        System.out.println(getRole() + " " + getName() + " attends to " + p.getName());
    }

    // Example of method overloading: work with no args
    public void work() {
        System.out.println(getName() + " is working.");
    }

    // Overloaded work method with a task description
    public void work(String task) {
        System.out.println(getName() + " is working on: " + task);
    }
}
