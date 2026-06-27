// @FunctionalInterface
// interface A{
//     void show();
// }

// public class ten_lambda {
//     public static void main(String[] args) {
//         A obj = () -> {
//             System.out.println("In new show");
//         };
//         obj.show();
//     }
// }


@FunctionalInterface
interface A{
    int add(int i, int j);
}

public class ten_lambda {
    public static void main(String[] args) {
        A obj = (int i, int j) -> {
            System.out.println("In new show");
            return i+j;
        };
        int result = obj.add(5, 10);
        System.out.println("Result: " + result);
    }
}


/*

Instead of creating another class B or using Anonymous inner class we can use lambda expression to implement the functional interface A and override the show method

        A obj = () -> System.out.println("In new show");

*/