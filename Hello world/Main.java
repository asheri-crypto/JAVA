
import java.util.Collection;
import java.util.ArrayList;

public class Main {
    public static void main (String[] args) {
        // Added <Object> generics for clean, modern Java type safety
        Collection<Object> c = new ArrayList<>();

        c.add("JDO");
        c.add("Jane");
        c.add(4);

        // Fixed: Capitalized 'Object'
        for (Object ob : c) {
            // Fixed: Check if the item is an Integer before casting to prevent a crash
            if (ob instanceof Integer) {
                int num = (Integer) ob;
                System.out.println(num); // Fixed: Spelled out System.out.println
            } else {
                System.out.println("Skipped text: " + ob);
            }
        }
    }
}
