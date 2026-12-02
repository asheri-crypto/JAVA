// HospitalExceptionDemo.java
// This file shows how Java exceptions work in a simple hospital example.
public class HospitalExceptionDemo {
    public static void main(String[] args) {
        System.out.println("Checking patient admission...");

        try {
            int patientAge = -5;

            if (patientAge < 0) {
                throw new IllegalArgumentException("Age cannot be negative.");
            }

            System.out.println("Patient age: " + patientAge);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            String patientName = "";

            if (patientName.isEmpty()) {
                throw new Exception("Patient name is missing.");
            }

            System.out.println("Patient name: " + patientName);
        } catch (Exception e) {
            System.out.println("Validation failed: " + e.getMessage());
        }

        try {
            int[] patientRecords = {10, 20};
            System.out.println(patientRecords[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("No patient record found at that index.");
        }

        System.out.println("Hospital system is still running safely.");
    }
}
