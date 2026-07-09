import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class fiive_bufferwriter_filewriter {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\MSI\\Downloads\\file1.txt";
        FileWriter writer = null;
        BufferedWriter bufferedWriter = null;
        try {
            File file1 = new File(filePath);
            writer = new FileWriter(file1, true); // This will append to the file instead of overwriting it
            bufferedWriter = new BufferedWriter(writer); //Instead of reading and writing one character at a time, we can read and write a whole line at a time using BufferedReader and BufferedWriter classes. This is more efficient than reading and writing one character at a time.
            bufferedWriter.write("Hello, this is a test file.");
            bufferedWriter.newLine(); //This will add a new line after the text
            bufferedWriter.write(65);
            char ch[] = {'H', 'e', 'l', 'l', 'o'};
            bufferedWriter.write(ch);
        } 
        catch (Exception e) {
            System.out.println(e);
        }
        finally {
            try {
                bufferedWriter.close(); //close the buffered writer to free up resources
                writer.close(); //close the file writer to free up resources
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
