
class Computer {

    public void playMusic() {
        System.out.println("The music is playing");
    }

    // Fixed naming to getMeAPen
    public String getMeAPen(int cost) {
        if (cost >= 10) {
            return "pen";
        } else {
            return "NOTHING";
        }
    }
}

public class methods { // Note: If your file is named methods.java, keep this lowercase for now
    public static void main(String[] args) {
    
        Computer laptop = new Computer();
        laptop.playMusic();
        
        // Calling the correctly spelled method
        String pen = laptop.getMeAPen(5);
        System.out.println(pen); 
    }
}