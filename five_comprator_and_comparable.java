
import java.util.*;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student{
        int age;
        String name;
        public Student(int age, String name){
            this.age = age;
            this.name = name;
        }

        public String toString(){
            return "Student [age=" + age +", name=" + name + "]";
        }
}



public class five_comprator_and_comparable {
    public static void main(String[] args) {
        // List<Integer> nums = new ArrayList<>();

        // Comparator<Integer> com = new Comparator<Integer>() {
        //     @Override
        //     public int compare(Integer i, Integer j) {
        //         if (i % 10 > j % 10)
        //             return 1;
        //         else
        //             return -1;
        //     }
        // };

        // nums.add(43);
        // nums.add(31);
        // nums.add(72);
        // nums.add(29);

        // Collections.sort(nums, com);

        // System.out.println(nums);

        Comparator<Student> com = new Comparator<Student>() {
            @Override
            public int compare(Student i, Student j){
                if (i.age > j.age)
                    return 1;
                else
                    return -1;
            }
        };
        
        List<Student> studs = new ArrayList<>();
        studs.add(new Student(21, "navin"));
        studs.add(new Student(12, "John"));
        studs.add(new Student(18, "parul"));
        studs.add(new Student(20, "kiran"));

        System.out.println(studs);
        Collections.sort(studs, com);
        for (Student s: studs)
            System.out.println(s);
    }
}

/* 
If we want to sort only on the last number and not the entire number then we need to use our own logic then we use comparator 
Comparator has a method called as compare 
Instead of using Collections.sort(studs, com); by passing 2 parameters we can do it by using comparable check using ai and learn
*/