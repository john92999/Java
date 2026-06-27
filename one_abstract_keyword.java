abstract class Car{
    public abstract void drive();
    public abstract void fly();

    public void playMusic(){
        System.out.println("Playing Music");
    }
}

abstract class Wagonr extends Car{
    public void drive(){
        System.out.println("Driving...");
    }

    // public void fly(){
    //     System.out.println("Fly....");
    // }
}

class updatedWagonr extends Wagonr{
    public void fly(){
        System.out.println("Flying....");
    }
}

public class one_abstract_keyword{
    public static void main(String args[]){
        // Car obj = new Wagonr();
        Car obj = new updatedWagonr();
        obj.drive();
        obj.playMusic();
    }
}

/*

When building Car i know how to play music but i donot know how to drive a car
If i want to use the car i can use it by creating car object Car obj = new Car() and we can call both the methods obj.drive() and obj.playMusic() 
As we donot know how to implement the car method we will just declare it public abstract void drive(); and someone else who extends my car will implement and define it.
When we are just defining method we will give abstract keyword, Abstarct keyword means i'm just giving you a abstarct idea of a car to have drive feature
Also to make the abstract method so class should be also abstract so we write abstarct class Car

And we cannot intiantate abstarct class so Car obj = new Car() is not possible So we write "Car obj = new Wagonr()" it is the class the extends the abstarct class
Also if there is anothet abstarct method we need to define method for that too.

if we donot want to define all the methods in a single then the one which implements only one method becomes abstarct class too so it will become abstarct class Wagonr and we cannot create object of abstarct class so "Car obj = new Wagonr()" also becomes wrong


*/