/*
 * ============================================================================
 * SERIALIZATION & DESERIALIZATION IN JAVA
 * ============================================================================
 *
 * WHAT IS SERIALIZATION?
 * ----------------------
 * Serialization is the process of converting an entire Java object into a
 * sequence of bytes so that it can be:
 *
 * 1. Saved into a file
 * 2. Sent over a network
 * 3. Stored in a database as binary data
 *
 * Java uses ObjectOutputStream for serialization.
 *
 *
 * WHAT IS DESERIALIZATION?
 * ------------------------
 * Deserialization is the reverse process.
 *
 * It converts the byte stream back into the original Java object.
 *
 * Java uses ObjectInputStream for deserialization.
 *
 *
 * WHY DO WE NEED IT?
 * ------------------
 * Suppose you have an Employee object containing:
 *      id
 *      name
 *      salary
 *
 * If the program closes, the object disappears from memory.
 *
 * Serialization lets you save the ENTIRE OBJECT.
 *
 * Later you can restore it exactly as it was.
 *
 *
 * ============================================================================
 * DIFFERENCE BETWEEN SERIALIZATION AND OTHER FILE CLASSES
 * ============================================================================
 *
 * FileWriter
 * ----------
 * Purpose:
 *      Writes CHARACTER data into a file.
 *
 * Example:
 *      fw.write("Hello");
 *
 * Can it write objects?
 *      NO
 *
 *
 * BufferedWriter
 * --------------
 * Purpose:
 *      Writes text faster using buffering.
 *
 * Example:
 *      bw.write("Hello");
 *
 * Can it write objects?
 *      NO
 *
 *
 * PrintWriter
 * -----------
 * Purpose:
 *      Conveniently writes formatted text.
 *
 * Example:
 *      pw.println("Hello");
 *      pw.printf(...)
 *
 * Can it write objects?
 *      NO
 *
 *
 * FileReader
 * ----------
 * Reads characters from a file.
 *
 * Cannot reconstruct Java objects.
 *
 *
 * BufferedReader
 * --------------
 * Reads text efficiently.
 *
 * Example:
 *      readLine()
 *
 * Cannot reconstruct Java objects.
 *
 *
 * ObjectOutputStream
 * ------------------
 * Writes COMPLETE JAVA OBJECTS.
 *
 * Example:
 *      out.writeObject(employee);
 *
 *
 * ObjectInputStream
 * -----------------
 * Reads COMPLETE JAVA OBJECTS.
 *
 * Example:
 *      Employee e = (Employee) in.readObject();
 *
 *
 * ============================================================================
 * SIMPLE COMPARISON
 * ============================================================================
 *
 * FileWriter
 *      "Hello"
 *
 * BufferedWriter
 *      "Hello"
 *
 * PrintWriter
 *      "Hello"
 *
 * ObjectOutputStream
 *      Employee Object
 *      Student Object
 *      ArrayList Object
 *      HashMap Object
 *      Any Serializable Object
 *
 *
 * ============================================================================
 * IMPORTANT POINTS
 * ============================================================================
 *
 * 1. Class MUST implement Serializable.
 *
 * 2. Serializable is a Marker Interface.
 *      Marker Interface = Interface having NO methods.
 *
 * 3. ObjectOutputStream serializes objects.
 *
 * 4. ObjectInputStream deserializes objects.
 *
 * 5. transient keyword
 *      Variables marked transient are NOT serialized.
 *
 * 6. static variables are NOT serialized.
 *
 * 7. serialVersionUID is used for version control of serialized objects.
 *
 *      private static final long serialVersionUID = 1L;
 *
 * If serialVersionUID changes, old serialized objects may not deserialize.
 *
 * ============================================================================
 * FLOW
 * ============================================================================
 *
 * Employee Object
 *        |
 *        |
 * ObjectOutputStream
 *        |
 *        |
 * employee.ser (binary file)
 *        |
 *        |
 * ObjectInputStream
 *        |
 *        |
 * Employee Object
 *
 * ============================================================================
 */

import java.io.*;

// Serializable is a marker interface (contains no methods)
class Employee implements Serializable {

    // Recommended for version control during serialization
    private static final long serialVersionUID = 1L;

    int id;
    String name;
    double salary;

    // This field will NOT be serialized
    transient String password;

    Employee(int id, String name, double salary, String password) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.password = password;
    }

    void display() {
        System.out.println("ID       : " + id);
        System.out.println("Name     : " + name);
        System.out.println("Salary   : " + salary);
        System.out.println("Password : " + password); // Will become null after deserialization
    }
}

public class eight_serilalization_deserialization {

    public static void main(String[] args) {

        Employee emp = new Employee(
                101,
                "John",
                85000,
                "MySecretPassword"
        );

        /*
         * ============================================================
         * SERIALIZATION
         * ============================================================
         *
         * FileOutputStream
         *      opens the file.
         *
         * ObjectOutputStream
         *      converts the object into bytes and stores it.
         */

        try (
                FileOutputStream fos = new FileOutputStream("employee.ser");
                ObjectOutputStream oos = new ObjectOutputStream(fos);
        ) {

            oos.writeObject(emp);

            System.out.println("Object Serialized Successfully.");

        } catch (IOException e) {
            e.printStackTrace();
        }

        /*
         * ============================================================
         * DESERIALIZATION
         * ============================================================
         *
         * FileInputStream
         *      reads bytes from file.
         *
         * ObjectInputStream
         *      reconstructs the original object.
         */

        try (
                FileInputStream fis = new FileInputStream("employee.ser");
                ObjectInputStream ois = new ObjectInputStream(fis);
        ) {

            Employee restored = (Employee) ois.readObject();

            System.out.println("\nObject Deserialized Successfully.\n");

            restored.display();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        /*
         * ============================================================
         * OUTPUT
         * ============================================================
         *
         * Object Serialized Successfully.
         *
         * Object Deserialized Successfully.
         *
         * ID       : 101
         * Name     : John
         * Salary   : 85000.0
         * Password : null
         *
         * Notice:
         * password becomes null because it is marked transient.
         *
         * ============================================================
         * REMEMBER
         * ============================================================
         *
         * FileWriter / BufferedWriter / PrintWriter
         *      -> Store TEXT
         *
         * FileReader / BufferedReader
         *      -> Read TEXT
         *
         * ObjectOutputStream
         *      -> Store OBJECT
         *
         * ObjectInputStream
         *      -> Read OBJECT
         *
         * Serialization
         *      Object --> Bytes
         *
         * Deserialization
         *      Bytes --> Object
         *
         * ============================================================
         */
    }
}