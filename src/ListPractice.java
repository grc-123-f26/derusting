import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListPractice {


  public static void main(String[] args) {
    // Create an empty ArrayList of Strings and assign it to a variable of type List
    List<String> items = new ArrayList<>();

    // Add 3 elements to the list (OK to do one-by-one)
    items.add("cherry");
    items.add("apple");
    items.add("date");
    System.out.println("start list: " + items);

    System.out.println("");
    // Print the element at index 1
    System.out.println("index 1: " + items.get(1));

    System.out.println("");
    // Replace the element at index 1 with a new value
    // (Do not insert a new value. The length of the list should not change)
    items.set(1, "banana");
    System.out.println("replacing index 1: " + items);

    System.out.println("");
    // Insert a new element at index 0 (the length of the list will change)
    items.add(0, "apricot");
    System.out.println("inserting at index 0: " + items);

    System.out.println("");
    // Check whether the list contains a certain string
    boolean hasBanana = items.contains("banana");
    System.out.println("Contains banana?: " + hasBanana);

    System.out.println("");
    // Iterate over the list using a traditional for-loop.
    // Print each index and value on a separate line
    System.out.println("for loop:");
    for (int i = 0; i < items.size(); i++) {
      System.out.println(i + ": " + items.get(i));
    }

    System.out.println("");
    // Sort the list using the Collections library
    Collections.sort(items);

    System.out.println("");
    // Iterate over the list using a for-each loop
    // Print each value on a second line
    System.out.println("sorted for each loop:");
    for (String item : items) {
      System.out.println(item);
    }

    /*
     * Usage tip!
     * 
     * Use a traditional for-loop when you need to use the index or you need to iterate in an
     * unconventional order (e.g. backwards)
     * 
     * Otherwise, if you're iterating the in the conventional order and don't need the
     * index values a for-each loop is cleaner.
     */
  }
}