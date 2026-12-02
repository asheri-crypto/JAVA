import java.util.ArrayList;
import java.util.List;

public class WildcardExample {
    public static void main(String[] args) {
        // 1. Properly declare and initialize an Integer list
        List<Integer> list1 = new ArrayList<>();
        list1.add(2); // Call the .add() method on the list object
      
        // 2. Properly declare and initialize a Double list
        List<Double> list2 = new ArrayList<>();
        list2.add(3.14);
        
        // 3. Call the display method for both lists
        display(list1);
        display(list2);
    }

    // 4. Use an upper-bounded wildcard (? extends Number) to accept both Integer and Double lists
    public static void display(List<? extends Number> list) {
        for (Number element : list) {
            System.out.println(element);
        }
    }
}

// to do erasure in GENERICS in java
