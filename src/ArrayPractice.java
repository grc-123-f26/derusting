public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] fruits = new String[4];
    System.out.println("Created array of size 4");

    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one
    fruits[0] = "apple";
    fruits[1] = "banana";
    fruits[2] = "cherry";
    fruits[3] = "mango";
    System.out.println("Values set");

    // Get the value of the array at index 2
    String atIndex2 = fruits[2];
    System.out.println("Value at index 2: " + atIndex2);

    // Get the length of the array
    int length = fruits.length;
    System.out.println("Length of array: " + length);

    // Iterate over the array using a traditional for loop and print out each item
    System.out.println("Traditional for loop:");
    for (int i = 0; i < fruits.length; i++) {
      System.out.println(fruits[i]);
    }

    // Iterate over the array using a for-each loop and print out each item
    System.out.println("For-each loop:");
    for (String fruit : fruits) {
      System.out.println(fruit);
    }
    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
