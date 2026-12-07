import java.util.*;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String str = "nmsld";
    // Find the length of the string
    System.out.println(str.length());
    // Concatenate (add) two strings together and reassign the result
    str = str + "gihkj";
    System.out.println(str);
    // Find the value of the character at index 3
    char charAtThree = str.charAt(3);
    System.out.println("character at index 3: " + charAtThree);
    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    boolean hasGIH = str.contains("gih");
    System.out.println("String contains gih: " + hasGIH);
    // Iterate over the characters of the string, printing each one on a separate line
    for (int i =0; i < str.length(); i++) {
      System.out.println(str.charAt(i));
    }
    // Create an ArrayList of Strings and assign it to a variable
    System.out.println();
    List<String> words = new ArrayList<>();
    // Add multiple strings to the List (OK to do one-by-one)
    words.add("Assembly");
    words.add("Rust");
    words.add("Java");
    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String join = String.join(", ", words);
    System.out.println("String joined: " + join);
    // Check whether two strings are equal
    String str1 = "hello";
    String str2 = "hello";
    boolean equal = str1.equals(str2);
    System.out.println("are string equals? " + equal);
    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
