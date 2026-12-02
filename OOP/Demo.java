

class Calculator { 
    int a; 

    public int add(int a, int b) { 
        int result = a + b; 
        return result; 
    } 
} 

public class Demo { 
    public static void main(String[] args) { 
        Calculator calc = new Calculator(); 
        int result = calc.add(23, 45); 
        System.out.println(result); 
    } 
}

/* 
   OOP in java 
   OBJECTS - PROPERTIES AND BEHAVIORS 
   to create an object we first need a class 
*/
