public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] arr = new String[4]; 


    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one
    arr[0] = "Hi";
    arr[1] = "Hi 2";
    arr[2] = "Hi 3";
    arr[3] = "Hi 4";

    // Get the value of the array at index 2
    //String item = arr[1];
    System.out.println("Value: " + arr[1]);
    // Get the length of the array
    System.out.println("Array length: " + arr.length); 
    // Iterate over the array using a traditional for loop and print out each item
    System.out.println();
    for (int i =0; i < arr.length; i++) {
      System.out.println(arr[i]);
    }
    // Iterate over the array using a for-each loop and print out each item
    for (String item : arr) {
      System.out.println(item);
    }
    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
