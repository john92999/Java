import java.util.*;
import java.util.function.Consumer;

public class two_foreach {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,7,3,2,6);
        //nums.forEach(n -> System.out.println(n));

        // Consumer<Integer> con = new Consumer<Integer>() {
        //     public void accept(Integer n){
        //         System.out.println(n);
        //     }
        // };

        Consumer<Integer> con = (Integer n) -> System.out.println(n);
        nums.forEach(con);
    }
}

/*

If we go into defination of foreach it takes an object of consumer, Consumer is a interface and we have to define it's method it has an method of class so we will create anonymous method while we do

Consumer s a functional interface so we can use lamnda expression too

*/