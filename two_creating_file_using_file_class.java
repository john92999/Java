import java.io.File;

//     public static void main(String[] args) {
//         try{
//         // File file1 = new File("C:\\Users\\MSI\\Downloads\\file1.txt");
//         // System.out.println(file1.exists()); // check if file exists or not
//         // System.out.println(file1.createNewFile()); // create new file

//         File dir = new File("C:\\Users\\MSI\\Downloads\\newDir");
//         dir.mkdir(); // create new directory
//         System.out.println(dir.exists()); // check if directory exists or not
//         }
//         catch(Exception e){
//             System.out.println(e);
//         }
//     }
// }


public class two_creating_file_using_file_class{
    public static void main(String[] args) {
        String filePath = "C:\\Users\\MSI\\Downloads\\file1.txt";
        String dir = "C:\\Users\\MSI\\Downloads\\newDir";
        try {
            File file1 = new File(filePath);
            File directory = new File(dir);
            System.out.println(file1.exists());
            System.out.println(file1.isDirectory());
            System.out.println("File exists: " + file1.exists());
            System.out.println(directory.isDirectory());
            System.out.println("Directory exists: " + directory.exists());

            File file2 = new File("C:\\Users\\MSI\\Downloads");
            String str[] = file2.list();
            int count = 0;
            for (String s : str) {
                System.out.println(s);
                count++;
            }
            System.out.println("Total files and directories: " + count);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

/*

To use IO we need to import java.io package

*/