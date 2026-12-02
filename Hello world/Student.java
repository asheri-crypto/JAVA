class Laptop {}
class Desktop {}

public class Student {
    // Overloaded method for Laptop
    public void writecodes(Laptop lp) {
        System.out.println("Coding on laptop.");
    }

    // Overloaded method for Desktop
    public void writecodes(Desktop dp) {
        System.out.println("Coding on desktop.");
    }

    public static void main(String[] args) {
        Student st = new Student();
        Laptop lp = new Laptop();
        Desktop dp = new Desktop();

        st.writecodes(lp);
        st.writecodes(dp);
    }    
}
