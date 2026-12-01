import java.util.HashMap;
import java.util.Map;

public class MapPractice {
  public static void main(String[] args) {
    // Create a HashMap with String keys and Integer values and
    // assign it to a variable of type Map
    Map<String, Integer> stringIntegerMap = new HashMap<>();

    // Put 3 different key/value pairs in the Map
    // (it's OK to do this one-by-one)
    stringIntegerMap.put("str1", 1);
    stringIntegerMap.put("str2", 2);
    stringIntegerMap.put("str3", 3);

    // Get the value associated with a given key in the Map
    int valueOfKey1 = stringIntegerMap.get("str1");
    System.out.println(valueOfKey1);

    // Find the size (number of key/value pairs) of the Map
    System.out.println(stringIntegerMap.size());

    // Replace the value associated with a given key (the size of the Map should not change)
    stringIntegerMap.put("str1", 4);
    System.out.println(stringIntegerMap.get("str1"));

    // Check whether the Map contains a given key
    if (stringIntegerMap.containsKey("str1")) {
      System.out.println("True");
    } else {
      System.out.println("False");
    }

    // Check whether the Map contains a given value
    if (stringIntegerMap.containsValue(1)) {
      System.out.println("True");
    } else {
      System.out.println("False");
    }

    // Iterate over the keys of the Map, printing each key
    for (String key : stringIntegerMap.keySet()) {
      System.out.println(key);
    }

    // Iterate over the values of the map, printing each value
    for (int value : stringIntegerMap.values()) {
      System.out.println(value);
    }

    // Iterate over the entries in the map, printing each key and value
    for (String key : stringIntegerMap.keySet()) {
      System.out.println("Key: " + key + ", " + "Value: " + stringIntegerMap.get(key));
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
