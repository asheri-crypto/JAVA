class GenMain {
    public static void main(String[] args) {
        int age = 14;
        String name = "JDO";

         display(name);
         display(age);

    }
    public static <T> void display(T value) {
        System.out.println("The value is " + value);
    }
}