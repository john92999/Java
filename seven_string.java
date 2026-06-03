/*

If we want to store a character stream we can use character array or we can create a string here
The String is not a primitivie type like int, float, double etc. but it's a class so it is in Capital letter
But in String class if we want to create a new object we need to use new keyword but in string it is not required

From the below code is executed the name key will be created in stack memory and it will reference to String object in the Heap memory and in the heap memory it will have the data John

As string is mostly used in Java we can create new object of it without using the new keywork
*/

public class seven_string {

    public static void main(String[] args) {
        
        //String name = "John";
        
        // String name = new String();
        // System.out.println(name);

        String name = new String("John");
        System.out.println(name);
        System.out.println("Hello" + name);

        System.out.println(name.charAt(1));

    }
    
}
