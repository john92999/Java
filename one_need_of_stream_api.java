import java.util.Arrays;
import java.util.List;

public class one_need_of_stream_api{
    public static void main(String[] args) {
        // List<Integer> nums = new ArrayList<>();
        // nums.add(4);
        List<Integer> nums = Arrays.asList(4,5,7,2); //Instead of adding numbers one by one we can do this
        int sum =0;

        for (int n : nums){
            if (n%2 ==0){
                n = n*2;
                sum = sum +n;
            }
        }
        System.out.println(nums); // Instead of doing all of these we can use Stream API
    }
}

/*

Stream is an interface which provides multiple methods like Filter

*/