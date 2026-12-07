import java.util.HashSet;
import java.util.Set;

public class SetPractice {
  public static void main(String[] args) {
    // Create a HashSet of Strings and assign it to a variable of type Set
    Set<String> animals = new HashSet<>();
    System.out.println("Empty set: " + animals);

    // Add 3 elements to the set
    // (It's OK to do it one-by-one)
    animals.add("cat");
    animals.add("dog");
    animals.add("bird");
    System.out.println("After adding 3: " + animals);

    // Check whether the Set contains a given String
    System.out.println("Contains \"dog\"? " + animals.contains("dog"));
    System.out.println("Contains \"fish\"? " + animals.contains("fish"));

    // Remove an element from the Set
    animals.remove("bird");
    System.out.println("After removing bird: " + animals);

    // Get the size of the Set
    int size = animals.size();
    System.out.println("Size: " + size);

    // Iterate over the elements of the Set, printing each one on a separate line
    System.out.println("Elements:");
    for (String animal : animals) {
      System.out.println(animal);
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
