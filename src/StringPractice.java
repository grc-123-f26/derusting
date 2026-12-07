import java.util.ArrayList;
import java.util.List;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String s = "yippee";
    // Find the length of the string
    System.out.println(s.length());
    // Concatenate (add) two strings together and reassign the result
    s = s+" yay";
    System.out.println(s);
    // Find the value of the character at index 3
    System.out.println(s.charAt(3));
    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    System.err.println(s.contains("yay"));
    // Iterate over the characters of the string, printing each one on a separate line
    for(int i = 0;i<s.length();i++){
      System.out.println(s.charAt(i));
    }
    // Create an ArrayList of Strings and assign it to a variable
    List<String> strings = new ArrayList<>();
    // Add multiple strings to the List (OK to do one-by-one)
    strings.add("hi");
    strings.add("hello");
    strings.add("hey");
    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String all = String.join("",strings);
    System.out.println(all);
    // Check whether two strings are equal
    System.out.println(all.equals(s));
    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
