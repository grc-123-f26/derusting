import java.util.ArrayList;
import java.util.List;

public class StringPractice {
  public static void main(String[] args) {
    // Create a string with at least 5 characters and assign it to a variable
    String strVar = "abcde";

    // Find the length of the string
    int strLength = strVar.length();
    System.out.println(strLength);

    // Concatenate (add) two strings together and reassign the result
    strVar = "abcde" + "fghijk";
    System.out.println(strVar);

    // Find the value of the character at index 3
    char[] strVarChars = strVar.toCharArray();
    System.out.println(strVarChars[3]);

    // Check whether the string contains a given substring (i.e. does the string have "abc" in it?)
    if (strVar.contains("abc")) {
      System.out.println("String contains \"abc\"");
    }

    // Iterate over the characters of the string, printing each one on a separate line
    for (char character : strVarChars) {
      System.out.println(character);
    }

    // Create an ArrayList of Strings and assign it to a variable
    List<String> arrayListOfStrings = new ArrayList<>();

    // Add multiple strings to the List (OK to do one-by-one)
    arrayListOfStrings.add("str1");
    arrayListOfStrings.add("str2");
    arrayListOfStrings.add("str3");

    // Join all of the strings in the list together into a single string separated by commas
    // Use a built-in method to achieve this instead of using a loop
    String joinedStrings = "";
    joinedStrings = joinedStrings.join(", ", arrayListOfStrings.get(0), arrayListOfStrings.get(1), arrayListOfStrings.get(2));
    System.out.println(joinedStrings);

    // Check whether two strings are equal
    String oneString = "1";
    String twoString = "2";

    if (oneString.equals(twoString)) {
      System.out.println("Equal!");
    } else {
      System.out.println("Not equal!");
    }

    /*
     * Reminder!
     * 
     * When comparing objects in Java we typically want to use .equals, NOT ==.
     * 
     * We use == when comparing primitives (e.g. int or char).
     */
  }
}
