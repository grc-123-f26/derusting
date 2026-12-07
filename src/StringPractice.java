import java.util.ArrayList;
import java.util.List;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String word = "Hello";
    // Find the length of the string
    int len = word.length();
    System.out.println(len);
    // Concatenate (add) two strings together and reassign the result
    word = word + " word";
    System.out.println(word);
    // Find the value of the character at index 3
    char c = word.charAt(3);
    System.out.println(c);
    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    System.out.println(word.contains(word));
    // Iterate over the characters of the string, printing each one on a separate line
    for (int i = 0; i < args.length; i++) {
      System.out.println(word.charAt(i));
    }
    // Create an ArrayList of Strings and assign it to a variable
    List<String> names = new ArrayList<>();
    // Add multiple strings to the List (OK to do one-by-one)
    names.add("Alex");
    names.add("Maria");
    names.add("Sam");
    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String joined = String.join(",", names);
    System.out.println(joined);
    // Check whether two strings are equal
    String a = "word";
    String b = "word";
    System.out.println(a.equals(b));
    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
