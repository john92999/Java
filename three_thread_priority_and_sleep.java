class Hi extends Thread{
    public void run(){
        for (int i =1;i<=100;i++){
            System.out.println("Hi");
            try{Thread.sleep(10);}
            catch(InterruptedException e){System.out.println(e);}
        }
    }
}

class Hello extends Thread{
    public void run(){
        for (int i =1;i<=100;i++)
            System.out.println("Hello");
    }
}

public class three_thread_priority_and_sleep {
    public static void main(String[] args) {
        Hi obj1 = new Hi();
        Hello obj2 = new Hello();

        System.out.println(obj1.getPriority());
        obj2.setPriority(10);

        obj1.start();
        obj2.start();
    }
}

/*

Range of priority goes from 1-10, where 1 is the least priority and 10 is the Highest priority and 5 is the default priority
We can make a thread execute qucker by setting priority as 10 by doing this it doesnot gaurantee that it will be executed first

*/