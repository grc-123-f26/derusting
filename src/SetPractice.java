import java.util.HashSet;
import java.util.Set;

public class SetPractice {
  public static void main(String[] args) {
    // Create a HashSet of Strings and assign it to a variable of type Set
    Set<String> cities = new HashSet<>();

    // Add 3 elements to the set
    // (It's OK to do it one-by-one)
    cities.add("Seattle");
    cities.add("Portland");
    cities.add("Boise");
    System.out.println("Set: " + cities);

    // Check whether the Set contains a given String
    System.out.println("Contains \"Seattle\"? " + cities.contains("Seattle"));

    // Remove an element from the Set
    cities.remove("Boise");
    System.out.println("After removing Boise: " + cities);

    // Get the size of the Set
    System.out.println("Size: " + cities.size());

    // Iterate over the elements of the Set, printing each one on a separate line
    for (String city : cities) {
      System.out.println(city);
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
