public class NumberPractice {
  public static void main(String args[]) {
    // Create a float with a negative value and assign it to a variable
    float myFloat = -2.1f;
    System.out.println(myFloat);
    // Create an int with a positive value and assign it to a variable
    int myInt = 35;
    // Use the modulo % operator to find the remainder when the int is divided by 3
    int result = myInt % 3;
    System.out.println(result);
    // Use the modulo % operator to determine whether the number is even
    // (A number is even if it has a remainder of zero when divided by 2)
    // Use an if-else to print "Even" if the number is even and "Odd"
    // if the number is odd.
    String evenNum = "Even";
    String oddNum = "Odd";
    if (myInt % 2 == 0) {
      System.out.println(evenNum);
    } else {
      System.out.println(oddNum);
    }
    // Divide the number by another number using integer division
    System.out.println(750/14);
    /*
     * Reminder!
     * 
     * When dividing ints, the result is rounded down.
     * Example: 
     * 7 / 3 = 2 when performing int division
     */

  }
}
