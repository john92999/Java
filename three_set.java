import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class three_set {
    public static void main(String[] args) {
        // Set<Integer> nums = new HashSet<>();
        Set<Integer> nums = new TreeSet<>();
        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(2);

        // for (Object n: nums){
        //     int num = (Integer)n;
        //     System.out.println(num*2);
        // }

        Iterator<Integer> values = nums.iterator();
        while(values.hasNext())
            System.out.println(values.next());
    }
}

/*

Sometimes we want a collection which has only unique values
When we see the result it will not be following the sequence, Treeset will get you results in sorted way
On top of collection we have one more interface called as iterable in Iterable we have Iterator, But the problem with iterator is it only gives one element
As we donot know how many values will be there we will use while loop and hasnext if there is next element only then it will say yes and it will print the next element
*/