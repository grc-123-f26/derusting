import java.util.ArrayList;

public class ListPractice {


  public static void main(String[] args) {
    // Create an empty ArrayList of Strings and assign it to a variable of type List
    ArrayList<String> sList = new ArrayList<>();

    // Add 3 elements to the list (OK to do one-by-one)

    sList.add("bob");
    sList.add("marge");
    sList.add("homie");

    // Print the element at index 1

    sList.get(1);

    // Replace the element at index 1 with a new value

    sList.set(1, "Marky");
    // (Do not insert a new value. The length of the list should not change)
    // Insert a new element at index 0 (the length of the list will change)

    sList.add(0, "Greg");

    // Check whether the list contains a certain string

    sList.contains("bob");

    // Iterate over the list using a traditional for-loop.

    for (int i = 0; i < sList.size(); i++) {
      System.out.println(sList.get(i));
    }

    // Print each index and value on a separate line
    for (int i = 0; i < sList.size(); i++) {
      System.out.println(i);
      System.out.println(sList.get(i));
    }

    // Sort the list using the Collections library

    sList.sort(null);

    // Iterate over the list using a for-each loop
    int index = 0;
    for (String string : sList) {
      System.out.println(string);
      System.out.println(index);
      index ++;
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