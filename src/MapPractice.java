import java.util.*;

public class MapPractice {
  public static void main(String[] args) {
    // Create a HashMap with String keys and Integer values and
    // assign it to a variable of type Map
    Map<String, Integer> map = new HashMap<>();
    // Put 3 different key/value pairs in the Map
    // (it's OK to do this one-by-one)
    map.put("Penguin", 1);
    map.put("Orca", 2);
    map.put("Panda", 3);
    // Get the value associated with a given key in the Map
    int val = map.get("Penguin");
    System.out.println(val);
    // Find the size (number of key/value pairs) of the Map
    System.out.println(map.size());
    // Replace the value associated with a given key (the size of the Map shoukld not change)
    map.replace("Orca", 22);
    // Check whether the Map contains a given key
    boolean hasPanda = map.containsKey("Panda");
    System.out.println("Cotains Panda: " + hasPanda);
    // Check whether the Map contains a given value
    boolean hasValue = map.containsValue(1);
    System.out.println("Contains Value 1: " + hasValue);
    // Iterate over the keys of the Map, printing each key
    for (String key : map.keySet()) {
      System.out.println(key);
    }
    // Iterate over the values of the map, printing each value
    System.out.println();
    for (int value : map.values()) {
      System.out.println(value);
    }
    // Iterate over the entries in the map, printing each key and value
    System.out.println("Entries: ");
    for (Map.Entry<String, Integer> entry : map.entrySet()) {
      System.out.println(entry.getKey() + " -> " + entry.getValue());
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
