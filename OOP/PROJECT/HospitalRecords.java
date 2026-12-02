// HospitalRecords.java
// A generic class that can store any type of hospital record.
public class HospitalRecords<T> {
    private T[] records;

    public HospitalRecords(T[] records) {
        this.records = records;
    }

    public void printAll() {
        for (T item : records) {
            if (item instanceof Person) {
                Person p = (Person) item;
                System.out.println(p.getName() + " -> " + p.getRole());
            } else {
                System.out.println(item);
            }
        }
    }

    // ERASURES: Java removes generic type information at runtime.
    public void demonstrateTypeErasure() {
        HospitalRecords<String> names = new HospitalRecords<>(new String[] {"Alice", "Bob"});
        HospitalRecords<Integer> ids = new HospitalRecords<>(new Integer[] {101, 102});

        System.out.println("\nERASURES (Type Erasure):");
        System.out.println("names class: " + names.getClass());
        System.out.println("ids class: " + ids.getClass());
        System.out.println("Both generic versions are the same class at runtime.");
        System.out.println("Java removes the generic type during compilation, so the JVM only sees Object-based code.");
    }
}
