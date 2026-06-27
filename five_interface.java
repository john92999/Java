// abstract class A {
//     public abstract void show();
//     public abstract void config();
// }

interface A {
    // int age; //This will give a error as we cannot create a variable in interface Every variable in an interface is public static final by default.

    int age = 28; // As it's final we need to initialize it at the time of declaration
    String area = "bangalore";
    void show();
    void config();
}

interface C {
    void run();
}

interface D extends A,C {
    void start();
}


class B implements A,C {
    public void show() {
        System.out.println("In B show");
    }

    public void config() {
        System.out.println("In B config");
    }
    public void run() {
        System.out.println("In B run");
    }
}

public class five_interface {
    public static void main(String[] args) {
        A obj;
        //obj = new A(); //This will give a error as we cannot create an object of interface
        obj = new B();
        obj.show();
        obj.config();
        //obj.run(); //This will give a error as we cannot call the method of C interface using A reference variable

        C obj1 = new B();
        obj1.run();
        System.err.println("Age: " + A.age);
    }
}


/*

Instead of using Abstract class we can use interface to achieve the same functionality. Every method in an interface is public abstract by default.

Interface is not a class, it is a collection of abstract methods. It is used to achieve abstraction and multiple inheritance in Java.

We can create a refernce of ineteface , but we cannot create an object of interface.

If we want to use the interface we need to create a class which implements the interface and not extends the interface. if we donot craete both the methods the class which implements the interface will become abstract class.


class  - class --> extends
interface - interface --> extends
class  - interface --> implements
*/