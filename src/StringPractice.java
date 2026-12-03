import java.util.ArrayList;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable

    String wordy = "birdy";

    // Find the length of the string

      wordy.length();
    // Concatenate (add) two strings together and reassign the result
    wordy += "Whirly";
    // Find the value of the character at index 3
    wordy.charAt(3);
    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    wordy.contains("Whir");
    // Iterate over the characters of the string, printing each one on a separate line
    for (int i = 0; i < wordy.length(); i++) {
      System.out.println(wordy.charAt(i));
    }

    // Create an ArrayList of Strings and assign it to a variable
    ArrayList<String> wordyList = new ArrayList<>();

    // Add multiple strings to the List (OK to do one-by-one)

    wordyList.add("Bingo");
    wordyList.add("Bango");
    wordyList.add("Bongo");

    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop

    String say = wordyList.toString();

    // Check whether two strings are equal

    say.equals("[Bingo, Bango, Bongo]");

    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
