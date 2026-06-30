import java.util.ArrayList;
import java.util.List;

public class Four_LowerBoundDemo {

    // Accepts a list of Integer OR any parent of Integer (Number, Object)
    static void addNumbers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("Added 10, 20, 30 into the list.");
    }

    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>();
        addNumbers(integerList);
        System.out.println("integerList: " + integerList);

        List<Number> numberList = new ArrayList<>();
        addNumbers(numberList);
        System.out.println("numberList: " + numberList);

        List<Object> objectList = new ArrayList<>();
        addNumbers(objectList);
        System.out.println("objectList: " + objectList);
    }
}

/*

This time we flip direction in the family tree. List<? super Integer> means: "I'll accept a list belonging to Integer, or any of Integer's parents — Number or Object." That's why List<Integer>, List<Number>, and List<Object> are all accepted by the same method.

Inside the method, adding Integer values is always safe, because no matter which parent type the real list actually is (Number or Object), an Integer will always fit comfortably inside it — a child always fits where a parent is expected.

What you can't safely do here is read items back out as Integer. If you wrote Integer x = list.get(0); inside this method, the compiler would block it — because the method genuinely doesn't know if the real list is List<Integer>, List<Number>, or List<Object>. It could only promise you get back, at most, a plain Object. So: lower bound = safe to write, unsafe to read as the specific type.

On Stack/Heap: each call to addNumbers creates a fresh Stack frame, with list pointing to whichever actual Heap object (integerList, numberList, or objectList) was passed in that particular call. The method itself never creates a new object — it just keeps adding Integer objects into whatever Heap-based list was handed to it.


*/