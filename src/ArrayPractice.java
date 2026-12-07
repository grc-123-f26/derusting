public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] colors = new String[4];
    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one
    colors[0] = "blue";
    colors[1] = "red";
    colors[2] = "pink";
    colors[3] = "orange";
   

    // Get the value of the array at index 2
    String val2 = colors[3];
    System.out.println(val2);

    // Get the length of the array
    int len = colors.length;
    System.out.println("Arr len: " + len);
    // Iterate over the array using a traditional for loop and print out each item
    for (int i = 0; i < colors.length; i++) {
      System.out.println("color " + (i+1) + " " + colors[i]);
    }
    // Iterate over the array using a for-each loop and print out each item
    for (String string : colors) {
      System.out.println(string);
    }
    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
