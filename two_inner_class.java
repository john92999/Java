/*
 * A class inside a class
 */
class A{
    public void show(){
        System.out.println("In A Show");
    }

    static class B{
        public void config(){
            System.out.println("In B Config");
        }
    }
}

public class two_inner_class{
    public static void main(String args[]){
        A obj = new A();
        obj.show();

        A.B obj1 = new A.B();
        obj1.config();
    }
}

/*

Inner class - A class inside a class
If we want to create a object of B direct B obj = new B(); we will get the error
If we compile this code we will get A.class and A$B.class it means B class belongs to A class so that's why we will be getting this error
If we wnat to access we need to use A.B obj1 = new A.B();
*/