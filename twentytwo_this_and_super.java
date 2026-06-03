class Parent{
    int a = 10;
}
public class twentytwo_this_and_super extends Parent{
    int a = 20;

    void display(){
        System.out.println(this.a);
        System.out.println(super.a);
    }
}
