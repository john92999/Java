abstract class Car{
    public abstract void drive();

    public void playMusic(){
        System.out.println("Playing Music");
    }
}

class Wagonr extends Car{
    public void drive(){
        System.out.println("Driving...");
    }
}

public class one_abstract_keyword{
    public static void main(String args[]){
        Car obj = new Wagonr();
        obj.drive();
        obj.playMusic();
    }
}
