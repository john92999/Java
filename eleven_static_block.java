public class eleven_static_block {
    public static void main(String[] args) {
        /*
        mobile obj1 = new mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        
        mobile obj2 = new mobile();
        obj2.brand = "Samsung";
        
        obj1.show();
        obj2.show(); 
        */

        try {
            Class.forName("mobile");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

class mobile{
    String brand;
    int price;
    //String name;
    static String name;

    public mobile(){
        brand = "";
        price = 200;
        System.out.println("In Constructor");
    }

    static{
        name = "phone";
        System.out.println("Static method called");
    }
    /*
    
    The mobile() above is called a constructor when object is created instead of giving obj1.price it will directly fetch the phone price as 200 so if you donot give the default is 200.
    So whenver a object is created the constructor is called

    static this method is called only once even if the many objects are created.

    Also static is called before the constructor gets called this is because when java files are compiled the class loads first and then the objects are instanstiated. The thing is the class will load only once.
    in JVM we have class loader it will load all the classes

    And if we donot call the object it wouldnot call the static block too

    If we want to load a class without creating the object we use the class.class
    Forname is a method in Class which loads the class
    This forname will throw a exception so we need to use try and catch block
    
    */

    public void show(){
        System.out.println(brand + " " + price + " "+ name);
    }
}

/*



*/