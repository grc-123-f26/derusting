import java.lang.reflect.Array;

public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] arr1 = new String[4];
    // Set the value of the array at each index to be a different String
    arr1[0] = "Apple";
    arr1[1] = "Banana";
    arr1[2] = "Cantaloupe";
    arr1[3] = "Durian";
    // It's OK to do this one-by-one ...Not sure what to do in this one, so skipping

    // Get the value of the array at index 2
    System.out.println(arr1[2]);
    // Get the length of the array
    System.out.println(arr1.length);
    // Iterate over the array using a traditional for loop and print out each item
    for(int i = 0; i < arr1.length; i++) {
      System.out.println(arr1[i]);
    }
    System.out.println("-------------");
    // Iterate over the array using a for-each loop and print out each item
    for (String myLines : arr1) {
      System.out.println(myLines);
    }
    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
