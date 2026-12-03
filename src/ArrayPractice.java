import java.util.ArrayList;

public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4

    String[] sList = new String[4];
    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one

    for (int i = 0; i < sList.length; i++) {
      sList[i] = "string#" + i;
    }

    // Get the value of the array at index 2

    System.out.println(sList[2]);

    // Get the length of the array

    System.out.println(sList.length);

    // Iterate over the array using a traditional for loop and print out each item
    for (int i = 0; i < sList.length; i++) {
      System.out.println(sList[i]);
    }

    // Iterate over the array using a for-each loop and print out each item
    for (String string : sList) {
      System.out.println(string);
    }

    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
