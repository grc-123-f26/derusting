import java.util.*;

public class SetPractice {
  public static void main(String[] args) {
    // Create a HashSet of Strings and assign it to a variable of type Set
    Set<String> set = new HashSet<>();
    // Add 3 elements to the set
    // (It's OK to do it one-by-one)
    set.add("String 1");
    set.add("String 2");
    set.add("String 3");
    // Check whether the Set contains a given String
    boolean hasString3 = set.contains("String3");
    System.out.println("Set contains String3: " + hasString3);
    // Remove an element from the Set
    set.remove("String 2");
    // Get the size of the Set
    System.out.println(set.size());
    // Iterate over the elements of the Set, printing each one on a separate line
    for (String str : set) {
      System.out.println(str);
    }
    /*
     * Warning!
     * 
     * The iteration order over the items in a HashSet is NOT GUARANTEED.
     * 
     * Even running the exact same program multiple times may give different results.
     * Do not use a HashSet if order is important! You can use a TreeSet if you
     * want items in sorted order, or an array or List if you want them in a specified
     * order.
     * 
     * Also remember that sets do NOT have duplicates.
     */
  }
}
