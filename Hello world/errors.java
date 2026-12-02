class Errors {
    public static void main(String[] args) {
        int num = 4;
        int den = 0;
        int result = 0; // Fixed: Given a starting value

        try {
            result = num / den; // Fixed: Added the missing semicolon
        } 
        catch (Exception e) { // Fixed: Capitalized 'Exception'
            System.err.println("Error: You cannot divide by zero!");
        }
    }
}

