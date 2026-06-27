
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class eight_bufferreader_scanner {
    public static void main(String[] args) throws IOException {
        System.out.println("Enter a number");
        
        // int num = System.in.read(); //read method returns a int value, But it gives the ascii value
        // System.out.println(num);
        
        // InputStreamReader in = new InputStreamReader(System.in);
        // BufferedReader bf = new BufferedReader(in);
        // int num = Integer.parseInt(bf.readLine());
        // bf.close();

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
    }
}

/*

Read can take only one method

Bufferreader ia a special class in Java which works with IO and it belongs to the package java.io the buffer reader class says to work with it it needs input of a reader class so we ue Input stream reader and input stream reader needs a object of input stream so we use System.in
Buffer reader is a resource so it is our responsibility to close it.

Instead of bufferreader we can use scanner scanner also need input as input stream so we use System.in

*/