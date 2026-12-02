// ==========================================
// PART 1: PACKAGES & IMPORTS
// ==========================================

// Locale represents a specific geographical, political, or cultural region.
// It is used to tailor information (like numbers, dates, and currencies) to user customs.
import java.util.Locale; 

// NumberFormat is an abstract base class that provides the interface for formatting 
// and parsing numbers for any chosen Locale.
import java.text.NumberFormat; 

// ==========================================
// PART 2: CLASS DECLARATION
// ==========================================
public class locale { 

    // ==========================================
    // PART 3: THE MAIN METHOD (Entry Point)
    // ==========================================
    public static void main(String[] args) { 
        
        // 1. DATA INITIALIZATION
        // A primitive double value representing a generic decimal number. 
        // By default, code-level literals use a period (.) as the decimal separator.
        double number = 12324.34; 

        // 2. LOCALE FORMATTER CREATION
        // NumberFormat.getNumberInstance() is a factory method that returns a general-purpose 
        // number formatter. Passing a 'Locale' object configures its separation rules.

        // Configures formatting for the United States (Uses ',' for thousands, '.' for decimals)
        NumberFormat usFormat = NumberFormat.getNumberInstance(Locale.US); 
        
        // Configures formatting for France (Uses a non-breaking space ' ' for thousands, ',' for decimals)
        NumberFormat franceFormat = NumberFormat.getNumberInstance(Locale.FRANCE); 
        
        // Configures formatting for Germany (Uses '.' for thousands, ',' for decimals)
        NumberFormat germanyFormat = NumberFormat.getNumberInstance(Locale.GERMANY); 

        // 3. DATA FORMATTING & OUTPUT
        // The .format() method dynamically takes the raw 'double' and converts it into a 
        // localized String representation based on the rules specified by the instance.

        // Prints: "US : 12,324.34"
        System.out.println("US : " + usFormat.format(number)); 
        
        // Prints: "FRANCE : 12 324,34" 
        System.out.println("FRANCE : " + franceFormat.format(number)); 
        
        // Prints: "GERMANY : 12.324,34"
        System.out.println("GERMANY : " + germanyFormat.format(number)); 
    } 
}
