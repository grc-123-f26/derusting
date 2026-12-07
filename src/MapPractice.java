import java.util.HashMap;
import java.util.Map;

public class MapPractice {
  public static void main(String[] args) {
    // Create a HashMap with String keys and Integer values and
    // assign it to a variable of type Map
    Map<String, Integer> ages = new HashMap<>();
    System.out.println("Empty map: " + ages);

    // Put 3 different key/value pairs in the Map
    // (it's OK to do this one-by-one)
    ages.put("Alice", 25);
    ages.put("Bob", 30);
    ages.put("Carlos", 22);
    System.out.println("After putting 3: " + ages);

    // Get the value associated with a given key in the Map
    System.out.println("Bob's age: " + ages.get("Bob"));

    // Find the size (number of key/value pairs) of the Map
    System.out.println("Size: " + ages.size());

    // Replace the value associated with a given key (the size of the Map shoukld not change)
    ages.put("Bob", 31);
    System.out.println("After replacing Bob: " + ages + " size = " + ages.size());

    // Check whether the Map contains a given key
    System.out.println("Contains key \"Alice\"? " + ages.containsKey("Alice"));
    System.out.println("Contains key \"Dana\"? " + ages.containsKey("Dana"));

    // Check whether the Map contains a given value
    System.out.println("Contains value 22? " + ages.containsValue(22));
    System.out.println("Contains value 30? " + ages.containsValue(30));

    // Iterate over the keys of the Map, printing each key
    System.out.println("Keys:");
    for (String name : ages.keySet()) {
      System.out.println(name);
    }

    // Iterate over the values of the map, printing each value
    System.out.println("Values:");
    for (int age : ages.values()) {
      System.out.println(age);
    }

    // Iterate over the entries in the map, printing each key and value
    System.out.println("Entries:");
    for (Map.Entry<String, Integer> entry : ages.entrySet()) {
      System.out.println(entry.getKey() + " = " + entry.getValue());
    }

    /*
     * Usage tip!
     * 
     * Maps are great when you want a specific key to value mapping.
     * Example: The key could be a person's name, and the value could be their phone number
     * 
     * However if your keys are simple ascending 0-indexed integers with no gaps
     * (0, 1, 2, 3, 4...) then an array or List is likely a better choice.
     * Example: If you want to store the order of songs in a playlist.
     * 
     * If you're finding that you're just wanting to store unordered values and the keys
     * are unimportant, a Set may be a better choice.
     * Example: If you want to hold the student ID numbers of everyone in a course,
     * and you don't care about any ordering.
     */
  }
}
