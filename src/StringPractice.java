import java.util.ArrayList;
import java.util.List;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String str = "Hello";
    // Find the length of the string
    System.out.println(str.length()); // 5

    // Concatenate (add) two strings together and reassign the result
    str = str + " World";
    System.out.println(str); // "Hello World"

    // Find the value of the character at index 3
    System.out.println(str.charAt(3)); // 'l'
    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    System.out.println(str.contains("abc")); // false     
    // Iterate over the characters of the string, printing each one on a separate line
    for (int i = 0; i < str.length(); i++) {
      System.out.println(str.charAt(i));
    }
    // Create an ArrayList of Strings and assign it to a variable
    List<String> list = new ArrayList<>();
    // Add multiple strings to the List (OK to do one-by-one)
    list.add("Alice");
    list.add("Bob");
    list.add("Christ");
    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String joined = String.join(", ", list);
    System.out.println(joined); // "Alice, Bob, Christ"
    // Check whether two strings are equal
    String str1 = "Hello";
    String str2 = "Hello";
    System.out.println(str1.equals(str2)); // true
    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
