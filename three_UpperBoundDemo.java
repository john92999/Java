import java.util.ArrayList;
import java.util.List;

public class three_UpperBoundDemo {

    // Accepts a list of Number OR any child of Number (Integer, Double, etc.)
    static double sumOfList(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) {
            total += n.doubleValue(); // every Number can convert itself to double
        }
        return total;
    }

    public static void main(String[] args) {
        List<Integer> intList = new ArrayList<>();
        intList.add(10);
        intList.add(20);
        intList.add(30);

        List<Double> doubleList = new ArrayList<>();
        doubleList.add(1.5);
        doubleList.add(2.5);

        System.out.println("Sum of integers: " + sumOfList(intList));
        System.out.println("Sum of doubles: " + sumOfList(doubleList));

        // This next line would NOT compile if uncommented:
        // intList.add(99); inside sumOfList -- not allowed, see explanation below
    }
}

/*

Number is like a parent in a family. Integer and Double are its children. List<? extends Number> means: "I'll accept a list belonging to Number's family — could be the parent type itself, or any of its children." That's why both List<Integer> and List<Double> are allowed into the same method.

Inside the method, you can safely treat every item as at least a Number, because no matter which child type it really is, all Numbers know how to do .doubleValue().

But if you tried to do list.add(5) inside sumOfList, the compiler would block you. Here's why, in plain words: the method doesn't actually know if the real list underneath is List<Integer> or List<Double>. If it let you add a plain 5 (an Integer) but the real list secretly is List<Double>, that would silently corrupt the list with the wrong type. So Java protects you by saying: "you can read from this list, but you can't write to it." Upper bound = safe to read, unsafe to write.

On the Stack/Heap side: when sumOfList(intList) is called, the Stack frame's list parameter points to the same Heap object as intList in main — same object, just viewed through a restricted lens that only allows reading.

*/