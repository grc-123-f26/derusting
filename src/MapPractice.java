import java.util.HashMap;
import java.util.Map;

public class MapPractice {
    public static void main(String[] args) {
        // Create a HashMap assigned to a Map variable
        Map<String, Integer> ages = new HashMap<>();

        // Put 3 different key/value pairs in the map
        ages.put("Ali", 20);
        ages.put("Omar", 21);
        ages.put("Sara", 22);

        // Get the value associated with a key
        System.out.println(ages.get("Ali"));

        // Find the size of the map
        System.out.println(ages.size());

        // Replace the value associated with an existing key
        ages.put("Ali", 23);

        // Check whether the map contains a given key
        System.out.println(ages.containsKey("Omar"));

        // Check whether the map contains a given value
        System.out.println(ages.containsValue(22));

        // Print each key
        for (String name : ages.keySet()) {
            System.out.println(name);
        }

        // Print each value
        for (int age : ages.values()) {
            System.out.println(age);
        }

        // Print each entry's key and value
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}