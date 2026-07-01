import java.util.List;

public class seven_method_reference {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David", "Paxmi");
        List<String> upperCaseNames = names.stream()
                .map(String::toUpperCase) // Method reference to convert to uppercase
                .toList();
        System.out.println(upperCaseNames);
    }
}

