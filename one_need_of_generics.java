class Box<T> {
    private T content;

    public void put(T item) {
        content = item;
    }

    public T get() {
        return content;
    }
}

public class one_need_of_generics{
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.put("Cricket bat");
        String item = stringBox.get(); // no casting needed!

        Box<Integer> intBox = new Box<>();
        intBox.put(100);
    }
}
/*

Imagine a box that can hold anything — a toy, a shoe, a sandwich. That's what ArrayList used to be like before generics (back in old Java). You'd write:

ArrayList list = new ArrayList();
list.add("Hello");
list.add(42); // oops, a number snuck in!

When you pull things out, Java doesn't know what's inside, so it treats everything as a generic Object. To use it as a String, you must "cast" it:
String s = (String) list.get(0); // works
String s2 = (String) list.get(1); // CRASH at runtime! It's actually an Integer

This is the core pain point: the box doesn't label what's inside, so mistakes only show up when the program is running — possibly months later, in production, at 2 AM. That's expensive and dangerous.

Generics fix this by letting you label the box at compile time:
ArrayList<String> list = new ArrayList<>();
list.add("Hello");
list.add(42); // Compiler error IMMEDIATELY: "cannot find symbol" / type mismatch

Now the compiler itself acts like a strict teacher checking your homework before you even hand it in, instead of finding out it's wrong during the final exam (runtime).
So "need of generics when we have collections" really means: collections existed before generics, but they were unsafe (anything could go in) and annoying (you had to cast everything coming out). Generics added a type parameter to collections so they became both safe and convenient.


Syntax and use of generics
The <T> you see is called a type parameter — think of it as a placeholder for "I'll tell you the real type later."

List<String> names = new ArrayList<>();   // T becomes String
List<Integer> ages = new ArrayList<>();   // T becomes Integer

T isn't special — it's just a convention (like calling a loop variable i). Common conventions: T = Type, E = Element, K/V = Key/Value, N = Number.

class Box<T> {
This says: "I'm creating a blueprint called Box. It works with some type, which I'll call T for now — I don't know yet if it'll hold Strings, Integers, or Dogs. I'll decide that later when I actually use the box."

private T content;
This is a variable declaration, just like private String name; or private int age; — except instead of a fixed type like String, the type is T, our placeholder. This line says: "Every Box has one slot inside it called content, and whatever goes in that slot will be of type T."
Think of it like a label on a shelf inside the box that says "Put your [T] here" — but the label is blank until you decide what T actually is.
private just means: nobody outside the Box class can directly reach in and grab content — they have to go through the box's own methods (put and get) to interact with it. It's like the box has no window, just a lid (put) and a hatch (get).

public void put(T item) {
        content = item;
    }
This is a method — a function that belongs to the class. Let's read it like English:

public → anyone can call this method from outside.
void → this method doesn't give anything back, it just does something (it doesn't return a value).
put → the name we chose for this method.
(T item) → this method needs you to hand it one thing, of type T, and we'll call that thing item while we're inside the method.
content = item; → take whatever was handed in (item) and store it in our private slot (content).

So put is literally just: "give me something, and I'll put it inside the box."

public T get() {
        return content;
    }
}
public → anyone can call it.
T (instead of void this time) → this method does give something back, and that something is of type T.
get() → no parentheses input needed — you're not handing anything in, you're asking to take something out.
return content; → hand back whatever is currently sitting in our private slot.

So get is: "open the box and hand me back whatever's inside."


*/