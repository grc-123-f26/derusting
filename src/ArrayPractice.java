public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4

    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one

    // Get the value of the array at index 2

    // Get the length of the array

    // Iterate over the array using a traditional for loop and print out each item

    // Iterate over the array using a for-each loop and print out each item

    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
     String[] list = {"Bob", "Steve", "Gary", "John"};
    System.out.println(list[2]);
    System.out.println(list.length);
    for (int i = 0; i < list.length; i++)
    {
      System.out.println(list[i]);
    }
    for (String word : list)
    {
      System.out.println(word);
    }
  }
}
