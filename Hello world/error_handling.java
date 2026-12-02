public class error_handling {
    public static void main(String[] args) {
        int num = 4;
        int den = 0;
        int result = 0;
        
        try {
            // Java automatically throws ArithmeticException here because den is 0
            result = num / den; 
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException error) {
            System.out.println("Error: Cannot divide by zero.");
        }
    }
}
