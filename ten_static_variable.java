public class ten_static_variable {
    public static void main(String[] args) {
        mobile obj1 = new mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        obj1.name = "SmartPhone";
        

        mobile obj2 = new mobile();
        obj2.brand = "Samsung";
        obj2.price = 1700;
        obj2.name = "SmartPhone";

        //after making static we are using the below code so both the name variable in both the objects will be effected
        obj1.name = "Phone";

        //Note: Static variable can be also called with class name instead of object name
        mobile.name = "phone2";

        obj1.show();
        obj2.show();
    }
}

class mobile{
    String brand;
    int price;
    //String name;
    static String name;

    public void show(){
        System.out.println(brand + " " + price + " "+ name);
    }
}

/*

In stack obj1 and obj2 will be created and the objects will be created in the heap and their address will be referenced in the stack memory
And here all the objects like ob1 and obj2 will have different values

If we want same value for all the objects then we reference it as static

here example we donot want name variable on mobile class should not be part of the object then we will reference it with static

So instaed of String name; we reference it as static String name after doing this name variable will be common to all the objects

Note: Static variable can be also called with class name instead of object name

in JVM there is a seperate space for static variables

*/