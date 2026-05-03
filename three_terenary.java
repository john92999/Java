public class three_terenary {
    public static void main(String[] args) {
        int m = 4;
        int result = 0;

        if (m%2==0)
            result = 10;
        else
            result = 20;
        System.out.println(result);

        //or

        int n = 5;
        int output = 0;

        output = n%2==0?10:20;

        System.out.println(output);
    }
}
