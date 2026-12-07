public class ArrayPractice {
    public static void main(String[] args) {
        // Create an array of Strings of size 4
        String[] words = new String[4];

        // Set each index to a different String
        words[0] = "apple";
        words[1] = "banana";
        words[2] = "orange";
        words[3] = "grape";

        // Get the value at index 2
        System.out.println(words[2]);

        // Get the length of the array
        System.out.println(words.length);

        // Print each item using a traditional for loop
        for (int i = 0; i < words.length; i++) {
            System.out.println(words[i]);
        }

        // Print each item using a for-each loop
        for (String word : words) {
            System.out.println(word);
        }
    }
}