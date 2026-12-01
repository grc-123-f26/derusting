import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListPractice {

  public static void main(String[] args) {
    // Create an empty ArrayList of Strings and assign it to a variable of type List
    List<String> stringArrayList = new ArrayList<>();
    System.out.println(stringArrayList);

    // Add 3 elements to the list (OK to do one-by-one)
    for (int i = 0; i < 3; i++) {
      String str = "str" + (i + 1);
      stringArrayList.add(str);
      System.out.println(stringArrayList.get(i));
    }

    // Print the element at index 1
    System.out.println(stringArrayList.get(1));

    // Replace the element at index 1 with a new value
    // (Do not insert a new value. The length of the list should not change)
    stringArrayList.set(1, "newVal");
    System.out.println(stringArrayList.get(1));

    // Insert a new element at index 0 (the length of the list will change)
    stringArrayList.addFirst("newElement");
    System.out.println(stringArrayList.get(0));
    System.out.println(stringArrayList.size());

    // Check whether the list contains a certain string
    if (stringArrayList.contains("str1")) {
      System.out.println("Contains str1");
    } else {
      System.out.println("No such string exists in array.");
    }

    // Iterate over the list using a traditional for-loop.
    // Print each index and value on a separate line
    for (int i = 0; i < stringArrayList.size(); i++) {
      System.out.println("Index: " + i + ", Value: " + stringArrayList.get(i));
    }

    // Sort the list using the Collections library
    Collections.sort(stringArrayList);

    // Iterate over the list using a for-each loop
    // Print each value on a second line
    System.out.println("First line: ");
    System.out.print("Second line: ");
    for (String str : stringArrayList) {
      System.out.print(str);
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