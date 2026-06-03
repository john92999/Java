public class twelve_static_method {
    public static void main(String[] args) {

        mobile obj1 = new mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        mobile.name = "SmartPhone";

        mobile.show1();

        mobile.show2();

        mobile.show3(obj1);
    }
}

class mobile{
    String brand;
    int price;
    static String name;

    public void show(){
        System.out.println(brand+ " "+ price + " " + name);
    }

    public static void show1(){
        System.out.println("In static method");
    }

    public static void show2(){
        //System.out.println(brand+ " "+ price + " " + name);
    }

    public static void show3(mobile obj){
        System.out.println(obj.brand+ " "+ obj.price + " " + name);
    }    
}

/*

We can call a static method using the class name withut using the object

we can use static variable like name in static variable but non static variable like brand and price cannot be used directly in static method as it donot which object value to take and give in show method

So if we want to pass the values we have to pass the object entirley when we pass a object we have to create method to accept it and sing the object reference we can call the variables

Also we are using the main as static method which means if we want to call main we first need to create the object of demo that means we cannot call main without the object of demo, But we all know that main is the starting point of execution if the execution is not started how can we create object of demo so there is a deadlock so to solve the proble we make the main method as static
This says to call main we donot need object of demo

*/