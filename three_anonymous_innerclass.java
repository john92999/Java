class A {
    public void show(){
        System.out.println("In A show");
    }
}

// class B extends A{
//     public void show(){
//         System.out.println("In B show");
//     }
// }

public class three_anonymous_innerclass {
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

If we want to change the behaviour of show Method we can create a new class B which extends three_anonymous_innerclass and override the show method
If the method is used only once why to create a new class for it so we can create a anonymous inner class which extends A and override the show method

        A obj = new A(){
            public void show(){
                System.out.println("In new show");
            }
        };

here after defining the method we are creating a object of A class and overriding the show method so when we call obj.show() it will call the new show method as it doesn't have a three_anonymous_innerclass$1.class it will create a anonymous inner class which extends A and override the show method

*/