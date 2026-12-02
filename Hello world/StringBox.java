// Defining the Generic Class
 class StringBox <T extends Number> {
    T value;
    
    public StringBox (T value) {
        this.value = value;
    }
} // Fixed: Added the missing closing bracket for the class


        // Fixed: Explicitly added <String> to enforce generic type safety
        StringBox<String> name = new StringBox<>("Jane");
        
        // Example of the flexibility of your class:
        StringBox<Integer> age = new StringBox<>(18); 

