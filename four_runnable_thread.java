// class Hi implements Runnable{
    // public void run(){
    //     for (int i =1;i<=5;i++){
    //         System.out.println("Hi");
    //         try{Thread.sleep(10);}
    //         catch(InterruptedException e){System.out.println(e);}
    //     }
    // }
// }

class Hello implements Runnable{
    public void run(){
        for (int i =1;i<=5;i++)
            System.out.println("Hello");
    }
}

// public class four_runnable_thread {
//     public static void main(String[] args) {
//         Runnable obj1 = new Hi();
//         Runnable obj2 = new Hello();

//         Thread t1 = new Thread(obj1);
//         Thread t2 = new Thread(obj2);

//         t1.start();
//         t2.start();
//     }
// }

public class four_runnable_thread {
    public static void main(String[] args) {
        Runnable obj1 = new Runnable() {
            public void run(){
            for (int i =1;i<=5;i++){
                System.out.println("Hi");
                try{Thread.sleep(10);}
                catch(InterruptedException e){System.out.println(e);}
        }
    }
        };
        Runnable obj2 = new Hello();

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();
    }
}

/*

If the class Hi wants to inhertit another class and also want to run as Thread using the extends it is not possible to inherit multiple classes at once
The thread class implements Runnable and in Runnable we have the method Run so instead of extending Thread we can implement uisng runnable

*/