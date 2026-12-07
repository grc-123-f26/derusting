public class ArrayPractice {
  public static void main(String[] args) {
    // Create an array of Strings of size 4
    String[] colors = new String[4];
   
    // Set the value of the array at each index to be a different String
    // It's OK to do this one-by-one
    
    colors[0] = "red";
    colors[1] = "green";
    colors[2] = "blue";
    colors[3] = "yellow";

    // Get the value of the array at Index 2
    String third = colors[2];
    System.out.println("Value at index 2: " + third);

    // Get the length of the array
    int length = colors.length;
    System.out.println("Length: " + length);

    // Iterate over the array using a traditional for loop and print out each item
    for (int i= 0;i < colors.length; i++) {
      System.out.println(colors[i]);
    }

    // Iterate over the array using a for-each loop and print out each item

    for (String color : colors) {
      System.out.println(color);
    }

    /*
     * Reminder!
     * 
     * Arrays start at index 0
     */
  }
}
