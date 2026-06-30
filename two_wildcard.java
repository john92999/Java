import java.util.ArrayList;
import java.util.List;

public class two_wildcard {

    // This method accepts a List of ANYTHING
    static void printList(List<?> list) {
        System.out.println("Printing list contents:");
        for (Object item : list) {
            System.out.println(" - " + item);
        }
    }

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("John");
        names.add("Wipro");

        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);

        // Same method works for BOTH types of lists
        printList(names);
        printList(numbers);
    }
}

/*

printList is one single method, but it can accept a List<String> AND a List<Integer> — completely different lists — without complaining. The ? literally means "I don't know what's inside, and I don't need to know, because I'm only going to read and print items, not add new ones."

Inside the loop, every item comes out as type Object (the most basic type everything inherits from) — because the method genuinely has no idea if it's looking at a String or Integer, so it plays it safe and treats everything as the generic Object.

In main, when you call printList(names), on the Stack, a new method frame is created for printList, and inside it, the parameter list is just a reference pointing back to the same names object sitting in the Heap — no copying happens, it's the same object, just looked at through a more general lens (List<?> instead of List<String>).


*/