@FunctionalInterface
interface A{
    void show();
}

class B implements A{
    public void show(){
        System.out.println("In B show");
    }
}

public class nine_functional_intefcae {
    public static void main(String[] args) {
        A obj = new B();
        obj.show();
    }
}

/*

A functional interface is an interface that contains only one abstract method.

If we write annotation @FunctionalInterface above the interface it will give a error if we are adding more than one abstract method in the interface.

*/