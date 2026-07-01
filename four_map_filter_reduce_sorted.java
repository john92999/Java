
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class four_map_filter_reduce_sorted {
    public static void main(String[] args) {
        List<Integer> nums = List.of(4,5,6,7,3,2,6);

        // Predicate<Integer> p = new Predicate<Integer>() {
        //     @Override
        //     public boolean test(Integer n) {
        //         return n % 2 == 0; // Check if the number is even
        //     }
        // };

        Function<Integer, Integer> f = n -> n * 2; // Lambda expression for doubling a number

        Predicate<Integer> p = n -> n % 2 == 0; // Lambda expression for even number check

        int result = nums.stream()
                .filter(p)                // Filter even numbers
                .map(f)         // Double the filtered numbers
                .reduce(0, Integer::sum); // Sum the doubled numbers
        System.out.println("Result: " + result);
    }
}

/*

If we go intomethod filter it takes Predicate as argument and returns Stream object
Predicate is a functional interface which takes one argument and returns test which is a boolean
Also predicate is a functional interface so we can use lambda expression instead of anonymous class

*/