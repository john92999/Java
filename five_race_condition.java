class Counter{
    int count;
    public void increment(){
        count++;
    }
}

public class five_race_condition {
    public static void main(String[] args) throws InterruptedException{
        Counter c = new Counter();
        Runnable obj1 = () ->{
            for(int i=1; i<=1000; i++){
                c.increment();
            }
        };
        Runnable obj2 = () ->{
            for(int i=1; i<=1000; i++){
                c.increment();
            }
        };
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c.count);
    }
}

/*

There are multiple times where we write thread by ourself our our framework will do this work for us
If there is one variale which is called by both the threads at once it doesnot know for which thread it shoould execute
So we need to make some variabke threadsafe if they are called by threads

*/