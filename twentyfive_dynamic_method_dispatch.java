class A{
    void show(){ System.out.println("A"); }
}
class B extends A{
    void show(){ System.out.println("B"); }
}
public class twentyfive_dynamic_method_dispatch{
    public static void main(String[] args){
        A obj = new B();
        obj.show();
    }
}
