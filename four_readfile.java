import java.io.File;
import java.io.FileReader;


public class four_readfile {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\MSI\\Downloads\\file1.txt";
        FileReader reader = null;
        try {
            File file1 = new File(filePath);
            reader = new FileReader(file1);
            int i = reader.read(); //read() method reads a single character from the file and returns its ASCII value. If the end of the file is reached, it returns -1.

            while(i!=-1) {
                System.out.println((char)i); //casting the ASCII value to char to print the character
                i = reader.read();
            }

            System.out.println(i);
        } 
        catch (Exception e) {
            System.out.println(e);
        }
        finally{
            try {
                reader.close(); //close the file reader to free up resources
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
