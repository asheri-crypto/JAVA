// ==========================================
// PART 1: PACKAGES & IMPORTS
// ==========================================

// Locale defines the specific geographic or cultural rules (like how decimals are written).
import java.util.Locale;

// Scanner is a text parser that can break down strings or input streams using regular expressions
// and convert them into primitive types (like double, int, etc.).
import java.util.Scanner;

// ==========================================
// PART 2: CLASS DECLARATION
// ==========================================
public class LocaleDemo {
    
    // ==========================================
    // PART 3: MAIN METHOD
    // ==========================================
    public static void main(String[] args) {

        // 1. INITIALIZING INPUT STREAM
        // Creates a standard Scanner object that listens to user input from the console (System.in).
        // By default, the Scanner inherits the system's default local region settings.
        Scanner input = new Scanner(System.in);

        // 2. CONFIGURING THE LOCALE OVERRIDE
        // This is the core line. It explicitly tells the scanner to parse inputs using 
        // French formatting rules. In France, commas (,) are used as decimal separators 
        // instead of periods (.). 
        // Without this line, entering "75,5" on an English system crashes with an InputMismatchException.
        input.useLocale(Locale.FRANCE);

        // 3. PROMPTING AND PARSING INPUT
        System.out.print("Enter your decimal mark (example: 75,5): ");
        
        // The .nextDouble() method scans the input token. Because we set the locale to FRANCE, 
        // it looks for a comma as the decimal point, reads "75,5", and internally converts it 
        // back into a standard computer-readable double value.
        double mark = input.nextDouble();

        // 4. DISPLAYING OUTPUT
        // Note: System.out.println() bypasses the Scanner's locale settings. 
        // It outputs using Java's standard internal layout or your system's default environment.
        // Therefore, it will print "75.5" (with a dot) even though you typed a comma.
        System.out.println("Your mark is: " + mark);

        // 5. RESOURCE MANAGEMENT
        // Closes the scanner to free up system memory and prevent resource leaks.
        input.close();
    }
}
