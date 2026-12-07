import java.util.HashMap;
import java.util.Map;

public class MapPractice {
  public static void main(String[] args) {
    // Create a HashMap with String keys and Integer values and
    // assign it to a variable of type Map
    Map<String, Integer> scores = new HashMap<>();

    // Put 3 different key/value pairs in the Map
    // (it's OK to do this one-by-one)
    scores.put("Jerry", 90);
    scores.put("Bob", 85);
    scores.put("Mqueen", 92);

    // Get the value associated with a given key in the Map
    Integer bobScore = scores.get("Bob");
    System.out.println(" score: " + bobScore);

    System.out.println("");
    // Find the size (number of key/value pairs) of the Map
    int size = scores.size();
    System.out.println("map size: " + size);

    System.out.println("");
    // Replace the value associated with a given key (the size of the Map shoukld not change)
    scores.replace("Bob", 88);
    System.out.println("replacing bob's score: " + scores);

    System.out.println("");
    // Check whether the Map contains a given key
    boolean hasJerry = scores.containsKey("Jerry");
    System.out.println("Contains jerry?: " + hasJerry);

    System.out.println("");
    // Check whether the Map contains a given value
    boolean has92 = scores.containsValue(92);
    System.out.println("Contains 92?: " + has92);

    System.out.println("");
    // Iterate over the keys of the Map, printing each key
    System.out.println("Keys:");
    for (String key : scores.keySet()) {
      System.out.println(key);
    }

    System.out.println("");
    // Iterate over the values of the map, printing each value
    System.out.println("Values:");
    for (Integer value : scores.values()) {
      System.out.println(value);
    }

    System.out.println("");
    // Iterate over the entries in the map, printing each key and value
    System.out.println("Entries:");
    for (Map.Entry<String, Integer> entry : scores.entrySet()) {
      System.out.println(entry.getKey() + ": " + entry.getValue());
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
