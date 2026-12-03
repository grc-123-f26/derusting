import java.util.HashSet;

public class SetPractice {
  public static void main(String[] args) {
    // Create a HashSet of Strings and assign it to a variable of type Set
    
    HashSet<String> sSet = new HashSet<>();

    // Add 3 elements to the set
    // (It's OK to do it one-by-one)

    sSet.add("Bike");
    sSet.add("Car");
    sSet.add("Turbospace Tunnel");

    // Check whether the Set contains a given String

    sSet.contains("Car");

    // Remove an element from the Set

    sSet.remove("Bike");

    // Get the size of the Set

    sSet.size();

    // Iterate over the elements of the Set, printing each one on a separate line

    for (String string : sSet) {
      System.out.println(string);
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
