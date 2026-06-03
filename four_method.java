public class four_method {
    public static void main(String[] args) { //main is a method which defines the start of execution
        
        Computer obj = new Computer();
        obj.playMusic();
        String str = obj.getMeApen(10);
        System.out.println(str);
    }
}

class Computer{

    public void playMusic(){ // void means return nothing
        System.out.println("Music Playing...");
    }

    public String getMeApen(int cost){ //here to call this method we need to give some input
        if (cost >= 10)
            return "pen";
        else
            return "nothing";
    }
}