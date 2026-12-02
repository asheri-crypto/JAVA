class calculator {

    public int sum (int a , int b){

        
        return a + b;

    }

    public int sum (int a , int b , int c){
        return a + b + c;
    }

    public double sum ( int a , double  b){
        return a + b;
    }

}

public class methods2 {
    public static void main(String[] args) {

        calculator calc = new calculator();
        int result =  calc.sum(3, 5);
        System.out.println(result);
    }
}
