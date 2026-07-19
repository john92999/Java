public class two_one_need_of_junit {
    public static void main(String[] args) {
        two_two_need_of_junit t = new two_two_need_of_junit();
        int result = t.divide(10, 5);
        if (result==2){
            System.out.println("test case passed");
        }
        else{
            System.out.println("Test Case Failed");
        }
        //The above is assertion that we think if the method is passing the expected result or not
        int result2 = t.divide(10, 0);
        if(result2 == 2)
            System.out.println("Test Case passed");
        else
            System.out.println("Test Case failed");
    }
}

/*

Instead of testing individual units if we test using Junit5 
here we need to just give the input and expected output, Junit will only verify if the test is the actual test matching the actual result and junit in it's own way will alet the developer whether the test case is passed or not

*/