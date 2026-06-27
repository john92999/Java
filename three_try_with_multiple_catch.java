public class three_try_with_multiple_catch {
    public static void main(String[] args) {
        int i = 1;
        int nums[] = new int [5];
        try 
        {
            int j = 8 / i;
            System.out.println(nums[10]);
        } 
        // catch (Exception e) 
        // {
        //     System.out.println("Something went wrong..." + e);
        // }
        catch(ArithmeticException e) 
        {
            System.out.println("Something went wrong..." + e); // this will give the error message along with java.lang.ArithmeticException: / by zero
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Something went wrong..." + e); // this will give the error message along with java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 5
        }
        catch (Exception e) 
        {
            System.out.println("Something went wrong..." + e); //This is like a parent class if there is any other error which is not handled by the above two catch blocks then it will be handled by this catch block
        }

        System.out.println("Bye");
    }
}

/*

When there is error in 7th line it wonn't goes to next line it will directly go to catch block
So instaed of giving a vauge statement we can give the specific error message like this:

catch (ArithmeticException e) 
{
    System.out.println("Something went wrong..." + e); // this will give the error message along with java.lang.ArithmeticException: / by zero
}

*/