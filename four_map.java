
import java.util.HashMap;
import java.util.Map;

public class four_map {
    public static void main(String[] args) {
        Map<String, Integer> students = new HashMap<>();
        students.put("Navin", 56);
        students.put("Harsh", 23);
        students.put("Sushil", 67);
        students.put("Kiran", 92);
        students.put("Harsh", 45);

        System.out.println(students.get("Harsh"));
        System.err.println(students.keySet());
        for(String key: students.keySet()){
            System.out.println(key +" : "+ students.get(key));
        }
    }
}

/*

Instead of having index value if we want name to the list then we use map and that is possible with key and value pair this can be achieved through Map
it will accept two parameeters one is the Key type and other is for the value
Va;ues can be repeat but keys cannot, So we can say key are set and values are list combination of these 2 are the map

*/