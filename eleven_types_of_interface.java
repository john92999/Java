/*
=========================================================
TYPES OF INTERFACES IN JAVA
=========================================================

There are mainly 4 types of interfaces in Java.

1. Normal Interface
2. Functional Interface (SAM Interface)
3. Marker Interface
4. Sealed Interface (Java 17+)

---------------------------------------------------------
1. NORMAL INTERFACE
---------------------------------------------------------

A Normal Interface is an interface that contains
more than one abstract method.

The implementing class must provide the implementation
for all the abstract methods.
*/

interface Animal {

    void eat();

    void sleep();
}

class Dog implements Animal {

    public void eat() {
        System.out.println("Dog is eating.");
    }

    public void sleep() {
        System.out.println("Dog is sleeping.");
    }
}

class NormalInterfaceExample {

    public static void main(String[] args) {

        Animal obj = new Dog();

        obj.eat();
        obj.sleep();
    }
}

/*
Output

Dog is eating.
Dog is sleeping.
*/


/*
=========================================================
2. FUNCTIONAL INTERFACE (SAM INTERFACE)
=========================================================

A Functional Interface contains only ONE abstract method.

SAM stands for Single Abstract Method.

It can have:
1. One abstract method
2. Any number of default methods
3. Any number of static methods

Functional interfaces are mainly used with Lambda Expressions.
*/

@FunctionalInterface
interface Calculator {

    int add(int a, int b);
}

class FunctionalInterfaceExample {

    public static void main(String[] args) {

        Calculator obj = new Calculator() {

            public int add(int a, int b) {
                return a + b;
            }
        };

        System.out.println("Sum = " + obj.add(10, 20));
    }
}

/*
Output

Sum = 30
*/


/*
=========================================================
3. MARKER INTERFACE
=========================================================

A Marker Interface does not contain any methods.

It is used only to provide special information
to the JVM or to the compiler.

Example:
Serializable
Cloneable
Remote
*/

interface Printable {

}

class Student implements Printable {

}

class MarkerInterfaceExample {

    public static void main(String[] args) {

        Student s = new Student();

        if (s instanceof Printable) {
            System.out.println("Student implements Printable interface.");
        }
    }
}

/*
Output

Student implements Printable interface.
*/


/*
=========================================================
4. SEALED INTERFACE (JAVA 17+)
=========================================================

A Sealed Interface restricts which classes
or interfaces can implement it.

Only the permitted classes can implement
the sealed interface.
*/

sealed interface Vehicle permits Car, Bike {

    void start();
}

final class Car implements Vehicle {

    public void start() {
        System.out.println("Car Started");
    }
}

final class Bike implements Vehicle {

    public void start() {
        System.out.println("Bike Started");
    }
}

class SealedInterfaceExample {

    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start();
        v2.start();
    }
}

/*
Output

Car Started
Bike Started
*/


/*
=========================================================
SUMMARY
=========================================================

1. Normal Interface
   - More than one abstract method.

2. Functional Interface
   - Exactly one abstract method.
   - Used with Lambda Expressions.

3. Marker Interface
   - No methods.
   - Used to provide metadata to JVM.

4. Sealed Interface
   - Restricts which classes can implement it.
   - Introduced in Java 17.

=========================================================
*/