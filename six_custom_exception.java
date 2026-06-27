class MyException extends Exception{
    public MyException(String str){

    }
}

public class six_custom_exception {
    public static void main(String[] args) {
        int i = 20;
        int j = 0;
        try {
            j = 18/i;
            if (j==0)
                throw new MyException("I don't want to print 0");
        } 
        catch (MyException e) {
            j = 18/1;
            System.out.println("the default output is : " + e);
        }
        catch(Exception e){
            System.out.println("Something went wrong" + e);
        }
        System.out.println("Bye");
    }
}

/*

If we want to throw our own exception we can do it by creating a class and it sould extend the Exception

*/