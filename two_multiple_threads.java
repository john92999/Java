class Hi extends Thread{
    // public void show(){
    //     for (int i =1;i<=10;i++)
    //         System.out.println("Hi");
    // }

    public void run(){
        for (int i =1;i<=100;i++)
            System.out.println("Hi");
    }
}

class Hello extends Thread{
    // public void show(){
    //     for (int i =1;i<=10;i++)
    //         System.out.println("Hello");
    // }

    public void run(){
        for (int i =1;i<=100;i++)
            System.out.println("Hello");
    }
}

public class two_multiple_threads {
    public static void main(String[] args) {
        Hi obj1 = new Hi();
        Hello obj2 = new Hello();

        // obj1.show();
        // obj2.show();

        obj1.start();
        obj2.start();
    }
}

/*

The moment we extend Class with threads the objects in the class becomes threads but the code doesnot run prarallely

For the object to become thread it should start the thread using object.start and also all the classes which has thread method should has run method

*/