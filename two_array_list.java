import java.util.ArrayList;
import java.util.Collection;

public class two_array_list {
    public static void main(String[] args) {

        // 1
        // Collection nums = new ArrayList();
        // nums.add(6);
        // nums.add(5);
        // nums.add(8);
        // nums.add(2);

        // for(int n: nums){
        // System.out.println(n);
        // }

        //2
        // Collection<Integer> nums = new ArrayList<>();

        // nums.add(6);
        // nums.add(5);
        // nums.add(8);
        // nums.add(2);

        // for (int n : nums) {
        //     System.out.println(n);
        // }

        //3
        Collection nums = new ArrayList<>();
        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(2);

        for (Object n: nums){
            int num = (Integer)n;
            System.out.println(num*2);
        }
    }
}


/*

On top we have collection this is a interface which we are using
There are more interfaces which implement the collection interface and these interfaces has their own class implementation
1) List --> ArrayList, linkedlist
2) Queue -->Dequeue
3) Set --> Hashset, Linked hash set

We donot have indexing for collection API

In Array we specify the type so we know array is of type intiger, So for collection too we have to specify the type or else they will be of object type so we get error while defining (int n: nums)

or else we can do typecasting after defining but the problem is if someone instead of integer if they use String or flat this may cause the issue so we use it at start and this may cause runtime error and our application can break
*/