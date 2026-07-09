import java.io.FileWriter;

public class three_filewriter {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\MSI\\Downloads\\file1.txt";
        try {
            // FileWriter writer = new FileWriter(filePath);
            FileWriter writer = new FileWriter(filePath, true); // This will append to the file instead of overwriting it
            writer.write("Hello, this is a test file.");
            writer.write(65);
            char ch[] = {'H', 'e', 'l', 'l', 'o'};
            writer.write(ch);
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
