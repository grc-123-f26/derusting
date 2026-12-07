import java.util.ArrayList;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String word = "hello";

    // Find the length of the string
    int length = word.length();
    System.out.println("length: " + length);

    System.out.println("");
    // Concatenate (add) two strings together and reassign the result
    word = word + " world";
    System.out.println("concat string: " + word);

    System.out.println("");
    // Find the value of the character at index 3
    char charAtThree = word.charAt(3);
    System.out.println("Character at 3: " + charAtThree);

    System.out.println("");
    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    boolean hasWorld = word.contains("world");
    System.out.println("Contains world?: " + hasWorld);

    System.out.println("");
    // Iterate over the characters of the string, printing each one on a separate line
    System.out.println("characters:");
    for (int i = 0; i < word.length(); i++) {
      System.out.println(word.charAt(i));
    }

    // Create an ArrayList of Strings and assign it to a variable
    ArrayList<String> words = new ArrayList<>();

    // Add multiple strings to the List (OK to do one-by-one)
    words.add("red");
    words.add("green");
    words.add("blue");

    System.out.println("");
    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String joined = String.join(", ", words);
    System.out.println("joined string: " + joined);

    System.out.println("");
    // Check whether two strings are equal
    String other =  "hello world";
    boolean isEqual = word.equals(other);
    System.out.println("Strings equal?: " + isEqual);

    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
