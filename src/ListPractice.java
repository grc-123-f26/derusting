import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListPractice {


  public static void main(String[] args) {
    // Create an empty ArrayList of Strings and assign it to a variable of type List
    List<String> colors = new ArrayList<>();
    System.out.println("Empty list: " + colors);

    // Add 3 elements to the list (OK to do one-by-one)
    colors.add("red");
    colors.add("green");
    colors.add("blue");
    System.out.println("After adding 3: " + colors);

    // Print the element at index 1
    System.out.println("Element at index 1: " + colors.get(1));

    // Replace the element at index 1 with a new value
    // (Do not insert a new value. The length of the list should not change)
    colors.set(1, "yellow");
    System.out.println("After set(1): " + colors + " size = " + colors.size());

    // Insert a new element at index 0 (the length of the list will change)
    colors.add(0, "purple");
    System.out.println("After add(0): " + colors + " size = " + colors.size());

    // Check whether the list contains a certain string
    System.out.println("Contains \"blue\"? " + colors.contains("blue"));
    System.out.println("Contains \"green\"? " + colors.contains("green"));

    // Iterate over the list using a traditional for-loop.
    // Print each index and value on a separate line
    System.out.println("Traditional for loop:");
    for (int i = 0; i < colors.size(); i++) {
      System.out.println(i + ": " + colors.get(i));
    }

    // Sort the list using the Collections library
    Collections.sort(colors);
    System.out.println("After sorting: " + colors);

    // Iterate over the list using a for-each loop
    System.out.println("For-each loop:");
    for (String color : colors) {
      System.out.println(color);
    }
    // Print each value on a second line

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