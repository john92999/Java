

public class two_try_and_catch {
    public static void main(String[] args) {
        int i = 0; // this we can say is a normal statement which will not give any error
        //int j = 8/i; // this statement can be ctitical because if the value of this is 0 then it will give run time error so we can say this is a critical statement

        try 
        {
            int j = 8 / i;
        } 
        catch (Exception e) // when it is throwing the excepttion it will be thrown as object so wen we catch it we can catch it as object of exception class "Exception"
        {
            System.out.println("Something went wrong...");
        }
    }
}
