import java.util.List;
import java.util.ArrayList;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String words = "Hello";

    // Find the length of the string
    System.out.println(words.length());

    // Concatenate (add) two strings together and reassign the result
    words = words + "?";
    System.out.println(words);

    // Find the value of the character at index 3
    System.out.println(words.charAt(3));

    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    System.out.println(words.contains("abc"));

    // Iterate over the characters of the string, printing each one on a separate line
    for(int i = 0; i < words.length(); i++)
    {
      System.out.println(words.charAt(i));
    }

    // Create an ArrayList of Strings and assign it to a variable
    List<String> list = new ArrayList<>();

    // Add multiple strings to the List (OK to do one-by-one)
    list.add("Are");
    list.add("You");
    list.add("Okay");

    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String join = String.join(",", list);
    System.out.println(join);

    // Check whether two strings are equal
    String s1 = "Hello";
    String s2 = "hello";
    System.out.println(s1.equals(s2));

    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
