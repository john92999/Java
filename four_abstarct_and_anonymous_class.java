abstract class A {
    public abstract void show();
}

// class B extends A{
//     public void show(){
//         System.out.println("In B show");
//     }
// }

public class four_abstarct_and_anonymous_class {
    public static void main(String[] args) {
        A obj = new A(){
            public void show(){
                System.out.println("In new show");
            }
        };
        obj.show();
    }
}

/*

Instead of creating a new class B which extends A and override the show method we can create a anonymous inner class which extends A and override the show method

        A obj = new A(){
            public void show(){
                System.out.println("In new show");
            }
        };


*/