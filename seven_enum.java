enum Status{
    Running, Stopped, Waiting, Sleeping
}


enum Laptop{
    Macbook(2000), Dell(1500), HP(1000), Lenovo(1200);
    private int price;

    private Laptop(int price){
        this.price = price;
    }

    public int getPrice(){
        return price;
    }

    public void setPrice(int price){
        this.price = price;
    }
}

public class seven_enum {
    public static void main(String[] args) {
        Status s = Status.Running;
        System.out.println(s);
        System.out.println("Ordinal: " + s.ordinal());
        Status[] s1 = Status.values();
        System.out.println("s1[0]");

        if (s == Status.Running) {
            System.out.println("Running");
        } else if (s == Status.Stopped) {
            System.out.println("Stopped");
        } else if (s == Status.Waiting) {
            System.out.println("Waiting");
        } else {
            System.out.println("Sleeping");
        }


        switch (s){
            case Running:
                System.out.println("Running");
                break;
            case Stopped:
                System.out.println("Stopped");
                break;
            case Waiting:
                System.out.println("Waiting");
                break;
            case Sleeping:
                System.out.println("Sleeping");
                break;
        }

        System.out.println("s.getClasss().getSuperclass()");


        Laptop l = Laptop.Macbook;
        System.out.println("Laptop: " + l);
        System.out.println("Price: " + l.getPrice());
    }
}


/*

Enum's are named constants.
S will be of type status
Running, Stopped, Waiting, Sleeping are objects of status class 
enum status is a class here

Enum in java extends the enum class
*/