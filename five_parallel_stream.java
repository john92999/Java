
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class five_parallel_stream {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(100000);
        Random rand = new Random();
        for (int i = 0; i < 10; i++) {
            nums.add(rand.nextInt(100));
        }
        System.out.println(nums);

        int sum1 = nums.stream().map(i -> i*2).reduce(0, (c, e) -> c + e);
        int sum2 = nums.stream().map(i -> i*2).mapToInt(i-> i).sum();
        int sum3 = nums.parallelStream().map(i -> i*2).mapToInt(i-> i).sum();
        System.out.println("Sum 1: " + sum1);
        System.out.println("Sum 2: " + sum2);
        System.out.println("Sum 3: " + sum3);
    }
}

/*

Prallel Stream is used to process the data in parallel. It uses multiple threads to process the data. It is faster than sequential stream. It is used when we have large amount of data to process.

*/