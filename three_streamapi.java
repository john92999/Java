
import java.util.*;
import java.util.stream.Stream;

public class three_streamapi {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(4,5,6,7,3,2,6);
        Stream<Integer> s1 = nums.stream();
        Stream<Integer> s2 = s1.filter(n -> n%2==0);
        Stream<Integer> s3 = s2.map(n -> n*2);
        s3.forEach(n-> System.out.println(n));
    }
}

/*

Stream API is an interface it reaturns the object of stream
Once we use the stream we cannot reuse it

If you run the program first time it will run but second time it throws error
Filter returns stream object so we will be storing in s2

If we want to use Map, Filter, Reduce, Sorted etc stream is best

*/