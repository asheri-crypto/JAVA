// Hospital.java
// Main class demonstrating OOP, hardcoded hospital settings, and generic storage in a small CHIK Hospital example.
public class Hospital {
    // HARSHCODES: fixed values written directly in the program
    private static final String HOSPITAL_NAME = "CHIK HOSPITAL";
    private static final String HOSPITAL_LOCATION = "Masaka, Kigali";
    private static final int MAX_PATIENTS_PER_DAY = 50;
    private static final String EMERGENCY_CONTACT = "0788-000-000";

    public static void main(String[] args) {
        System.out.println("Welcome to " + HOSPITAL_NAME + " in " + HOSPITAL_LOCATION);
        showHospitalHardcodes();

        Patient p1 = new Patient("John Doe", 30, "P001", "Fever and cough");
        Doctor d1 = new Doctor("Alice Smith", 40, "D001", "General Medicine");
        Nurse n1 = new Nurse("Beatrice Kay", 28, "N001", "General Ward");

        System.out.println("Patient name (via getter): " + p1.getName());

        Person personDoc = d1;
        Person personNurse = n1;
        Person personPatient = p1;

        personDoc.showInfo();
        personNurse.showInfo();
        personPatient.showInfo();

        d1.attendPatient(p1);
        d1.attendPatient(p1, "Influenza");
        n1.attendPatient(p1);

        d1.work();
        d1.work("Reviewing lab results");
        n1.work();
        n1.work("Checking vital signs");

        p1.setSymptoms("Cough and mild fever");
        p1.requestHelp();

        Person[] people = {personPatient, personDoc, personNurse};
        HospitalRecords<Person> records = new HospitalRecords<>(people);

        System.out.println("\nGeneric hospital record list:");
        records.printAll();
        records.demonstrateTypeErasure();

        for (Person p : people) {
            System.out.println(p.getName() + " is a " + p.getRole());
        }
    }

    public static void showHospitalHardcodes() {
        System.out.println("\nHARSHCODES: fixed values assigned directly in the source code.");
        System.out.println("Hospital Name: " + HOSPITAL_NAME);
        System.out.println("Location: " + HOSPITAL_LOCATION);
        System.out.println("Max patients per day: " + MAX_PATIENTS_PER_DAY);
        System.out.println("Emergency contact: " + EMERGENCY_CONTACT);
        System.out.println("These values are hardcoded because the program uses them directly without reading them from a database or file.");
    }
}
