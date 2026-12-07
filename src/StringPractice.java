import java.util.ArrayList;

public class StringPractice {
    public static void main(String[] args) {
        // Create a String with at least 5 characters
        String text = "Hello";

        // Find the length
        System.out.println(text.length());

        // Concatenate two Strings and reassign the result
        text = text + " world";

        // Get the character at index 3
        System.out.println(text.charAt(3));

        // Check whether the String contains a substring
        System.out.println(text.contains("world"));

        // Print each character on a separate line
        for (int i = 0; i < text.length(); i++) {
            System.out.println(text.charAt(i));
        }

        // Create an ArrayList of Strings
        ArrayList<String> words = new ArrayList<>();

        // Add multiple Strings
        words.add("apple");
        words.add("banana");
        words.add("orange");

        // Join the Strings with commas using a built-in method
        String joined = String.join(",", words);
        System.out.println(joined);

        // Check whether two Strings are equal
        String first = "apple";
        String second = "apple";

        System.out.println(first.equals(second));
    }
}