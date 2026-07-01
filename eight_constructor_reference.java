
import java.util.List;

class Student {
    private String name;
    private int age;
    public Student(){

    }

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class eight_constructor_reference {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David", "Paxmi");
    
        List<String> upperCaseNames = names.stream()
                .map(String::new) // Constructor reference to create new String objects
                .toList();

        List<Student> students = new java.util.ArrayList<>();

        // for(String name : upperCaseNames) {
        //     students.add(new Student(name)); // Using constructor reference to create Student objects
        // }

        students = upperCaseNames.stream()
                .map(Student::new) // Constructor reference to create Student objects
                .toList();

        System.out.println(students);
    }
}

/*

If we waant to create a student object based on the name we can use constructor reference

*/