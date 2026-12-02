
// creaing a class
public class start {

    // creating a methid that is static
    public static void main (String [] args){

        // creating a printing method that will print the argument
        System.out.println("The beginning of the program");
         
        // creating an object from a class

        User you = new User();

        // we created a class and we will assign the properties to our definition of the class 
        //to our specific object  called asheri

        you.name = "Asheri";
        you.membership = "Gold";
        you.age = 30;

        // we can also create another object with another properties

        User him = new User();

        him.name = "Lucky";
        him.membership = "Silver";
        him.age = 30 ;

        System.out.println(you.name + " with " + you.age + " years has a " + you.membership + " membership" );
        System.out.println(him.name + " with " + him.age + " years has a " + him.membership + " membership");

      
    }

}