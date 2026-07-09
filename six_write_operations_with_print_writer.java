import java.io.PrintWriter;

public class six_write_operations_with_print_writer {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\MSI\\Downloads\\file1.txt";
        try {
            PrintWriter writer = new PrintWriter(filePath); // PrintWriter is a class that allows us to write formatted text to a file. It provides methods to write strings, characters, and other data types to a file.
            writer.write("Hello, this is a test file.");
            writer.write(65);
            char ch[] = {'H', 'e', 'l', 'l', 'o'};
            writer.write(ch);
            writer.println(); //This will add a new line after the text
            writer.close();
            System.out.println("File written successfully.");
        } 
        catch (Exception e) {
            System.out.println(e);
        }
        finally {
            System.out.println("File writing operation completed.");
        }
    }
}
