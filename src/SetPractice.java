import java.util.HashSet;
import java.util.Set;

public class SetPractice {
  public static void main(String[] args) {
    // Create a HashSet of Strings and assign it to a variable of type Set
    Set<String> fruits = new HashSet<>();

    // Add 3 elements to the set
    // (It's OK to do it one-by-one)
    fruits.add("apple");
    fruits.add("banana");
    fruits.add("cherry");

    System.out.println("");
    // Check whether the Set contains a given String
    boolean hasBanana = fruits.contains("banana");
    System.out.println("Contains banana?: " + hasBanana);

    System.out.println("");
    // Remove an element from the Set
    fruits.remove("banana");
    System.out.println("removing banana: " + fruits);

    System.out.println("");
    // Get the size of the Set
    int size = fruits.size();
    System.out.println("set size: " + size);

    System.out.println("");
    // Iterate over the elements of the Set, printing each one on a separate line
    System.out.println("set elements:");
    for (String fruit : fruits) {
      System.out.println(fruit);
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
