public class five_throw_exception {
    public static void main(String[] args) {
        int i = 5;
        int j = 0;
        try {
            j = 18/i;
            if (j==0)
                throw new ArithmeticException("I don't want to print 0");
        } 
        catch (ArithmeticException e) {
            // System.out.println("Cannot divide by zero");
            j = 18/1;
            System.out.println("the default output is : " + j);
        }
        catch(Exception e){
            System.out.println("Something went wrong" + e);
        }
        System.out.println("Bye");
    }
}

/*

Instead of giving a message i want to handle it if someone gives it divide by 0 i want to divide it by 1

or else if i = 20 instead of giving the output as 0 we want to tell the default output is zero that means we want to call the catch block eventhough it is not getting called so then we use throws method

*/