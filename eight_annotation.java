class A{
    public void show(){
        System.out.println("In A show");
    }
}

// class B extends A{
//     public void Show(){
//         System.out.println("In B show");
//     }
// }

class B extends A{
    @Override
    public void show(){
        System.out.println("In B show");
    }
}

public class eight_annotation {
    public static void main(String[] args) {
        B obj = new B();
        obj.show();   
    }
}

/*

Annotation is a form of metadata that provides data about a program but is not part of the program itself.
Above we are overriding show method of A with B

here we can see the method in A has show and method in B has Show so it is not overriding the method of A but it is creating a new method in B class and when we call obj.show() it will call the method of A class and not B class

so we will give @Override annotation to the method in B class so that it will give a error if we are not overriding the method of A class

There are so may annotations some of them @deprectade are used on class, Some of them on variables when we using Hibernate or spring boot we will use @Autowired, @Component, @Service, @Repository, @Controller etc
*/