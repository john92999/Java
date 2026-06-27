// class A{
//     public void show(){
//         try{
//             Class.forName("calc");
//         }
//         catch(ClassNotFoundException e){
//             System.out.println("Not able to find the class" + e);
//         }
//     }
// }


class A{
    public void show() throws ClassNotFoundException{
            Class.forName("calc");
    }
}


public class seven_throws {

    static{
        System.out.println("class loaded");
    }
    public static void main(String[] args) {
        A obj = new A();
        try{
            obj.show();
        }
        catch(ClassNotFoundException e){
            System.out.println(e);
            e.printStackTrace(); //this is used to track entire method calls
        }
    }
}

/*

Suppose we have two methods, D() and E(), and both contain code that may throw an exception.

And we have method C which is calling both D and E so instead of writing try, catch seperatly for both of them in the C we can use the try catch while calling both the methods D and E

Even if you work like this it will give you an issue. It will say there is an issue in method D() and E() and it will stop the execution.

so we will weite D() throws exception and E() throws exception this means if there is a exception method D or E will not handle it but whoever is calling it will handle it.So we are ducking it

So C should have try catch if not the responsibility goes to main to implement it. this should be for checked exception.

So for I/O and SQL there will be checked exception

*/