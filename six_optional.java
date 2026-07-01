
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class six_optional {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Paxmi");
        // String name = names.stream()
        //         .filter(n -> n.startsWith("L"))
        //         .findFirst()
        //         .orElse("Not Found");
        // System.out.println(name);

        Optional<String> name = names.stream()
                .filter(n -> n.startsWith("L"))
                .findFirst();
        System.out.println(name.orElse("Not Found"));
    }
}

/*

Optional is a container object which may or may not contain a value. It is used to avoid null pointer exception. It is introduced in Java 8. It is a generic class. It has three methods: of(), empty() and ofNullable(). It is used to represent a value that may be present or absent.

*/