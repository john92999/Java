// public class nine_try_with_resources {
//     public static void main(String[] args) {
//         int i = 0;
//         int j = 0 ;
//         try
//         {
//             j = 18/i;
//         }
//         catch(Exception e)
//         {
//             System.out.println("Something went wrong" + e);
//         }
//         finally
//         {
//             System.out.println("Bye");
//         }
//     }
// }

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class nine_try_with_resources{
    public static void main(String[] args) throws IOException{
        int num = 0;
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
            num = Integer.parseInt(br.readLine());
            System.out.println(num);
        }
    }
}

/*

If we have try and we donot want to use catch we can write finally

if we want to print B irresrespective if we get error or not we need to keep it in finally block

When we want to close resource we will use finally method

If we don't want to us efinally to close a resource we can declare it inside the try block BufferedReader br = new BufferedReader(new InputStreamReader(System.in) once the execution is done it will automatically close the connection
*/