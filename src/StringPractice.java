import java.util.ArrayList;
import java.util.List;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String word = "hello";
    System.out.println("String: " + word);

    // Find the length of the string
    int length = word.length();
    System.out.println("Length: " + length);

    // Concatenate (add) two strings together and reassign the result
    word = word + " world";
    System.out.println("After concatenation: " + word);

    // Find the value of the character at index 3
    char charAt3 = word.charAt(3);
    System.out.println("Character at index 3: " + charAt3);

    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    System.out.println("Contains \"world\"? " + word.contains("world"));
    System.out.println("Contains \"abc\"? " + word.contains("abc"));

    // Iterate over the characters of the string, printing each one on a separate line
    System.out.println("Characters:");
    for (int i = 0; i < word.length(); i++) {
      System.out.println(word.charAt(i));
    }

    // Create an ArrayList of Strings and assign it to a variable
    List<String> names = new ArrayList<>();

    // Add multiple strings to the List (OK to do one-by-one)
    names.add("Acosta");
    names.add("Theo");
    names.add("Clarie");
    System.out.println("List: " + names);

    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String joined = String.join(",", names);
    System.out.println("Joined: " + joined);

    // Check whether two strings are equal
    String a = "Java";
    String b = "Java";
    String c = "java";
    System.out.println("\"Java\" equals \"Java\"? " + a.equals(b));
    System.out.println("\"Java\" equals \"java\"? " + a.equals(c));

    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
