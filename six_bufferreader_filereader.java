import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class six_bufferreader_filereader {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\MSI\\Downloads\\file1.txt";
        FileReader reader = null;
        BufferedReader bufferedReader = null;
        try {
            File file1 = new File(filePath);
            reader = new FileReader(file1);
            bufferedReader = new BufferedReader(reader);
            String str = bufferedReader.readLine(); //readLine() method reads a whole line from the file and returns it as a String. If the end of the file is reached, it returns null.
            while (str != null) {
                System.out.println(str);
                str = bufferedReader.readLine();
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                bufferedReader.close();
                reader.close();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
