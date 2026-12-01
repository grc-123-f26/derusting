import java.util.Arrays;

public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] arrayOfFourStrings = new String[4];
    System.out.println(arrayOfFourStrings.length);

    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one
    for (int i = 0; i < arrayOfFourStrings.length; i++) {
      arrayOfFourStrings[i] = "str" + (i + 1);
    }
    System.out.println(Arrays.toString(arrayOfFourStrings));

    // Get the value of the array at index 2
    String valAtIdx2 = arrayOfFourStrings[2];
    System.out.println(valAtIdx2);

    // Get the length of the array
    int arrayLength = arrayOfFourStrings.length;
    System.out.println(arrayLength);

    // Iterate over the array using a traditional for loop and print out each item
    for (int i = 0; i < arrayLength; i++) {
      System.out.println(arrayOfFourStrings[i]);
    }
    
    // Iterate over the array using a for-each loop and print out each item
    for (String str : arrayOfFourStrings) {
      System.out.println(str);
    }

    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
