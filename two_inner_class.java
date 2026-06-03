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
