/*
 * If we want to store multiple values in one single variable we use Array
 */
public class one_array{
    public static void main(String args[]){
        int num[] = {5,6,7};
        int nums[] = new int[4];

        nums[0] = 4;
        nums[1] = 8;
        nums[2] = 3;
        nums[3] = 7;

        for(int i=0;i<nums.length;i++){
            System.out.println(nums[i]);
        }

        for(int n : nums){
            System.out.println(n);
        }
    }
}
