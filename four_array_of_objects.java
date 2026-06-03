class Student{
    int rollno;
    String name;
    int marks;
}

public class four_array_of_objects{
    public static void main(String args[]){
        Student s1 = new Student();
        s1.rollno = 1;
        s1.name = "Navin";
        s1.marks = 88;

        Student s2 = new Student();
        s2.rollno = 2;
        s2.name = "Harsh";
        s2.marks = 67;

        Student s3 = new Student();
        s3.rollno = 3;
        s3.name = "Kiran";
        s3.marks = 97;

        Student students[] = {s1,s2,s3};

        for(Student stud : students){
            System.out.println(stud.rollno + " " + stud.name + " " + stud.marks);
        }
    }
}
