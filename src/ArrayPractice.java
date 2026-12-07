public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] words = new String [4];
    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one
    words[0] = "Tom";
    words[1] = "Jerry";
    words[2] = "Neymar";
    words[3] = "Jacob";
    
    // Get the value of the array at index 2
    String third = words[2];
    System.out.println("Index 2: " + third);

    // Get the length of the array
    int length = words.length;
    System.out.println("Length of the array: " + length);

    // Iterate over the array using a traditional for loop and print out each item
    for (int i = 0; i < words.length; i++)
      System.out.println(words[i]);

    // Iterate over the array using a for-each loop and print out each item
    for (String word : words)
      System.out.println(word);
    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
