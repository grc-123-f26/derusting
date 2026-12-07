public class NumberPractice {
  public static void main(String args[]) {
    // Create a float with a negative value and assign it to a variable
    float negativeFloat = -3.5f;
    System.out.println("negative float: " + negativeFloat);
    System.out.println("");

    // Create an int with a positive value and assign it to a variable
    int positiveInt = 7;
    System.out.println("positive int: " + positiveInt);
    System.out.println("");

    // Use the modulo % operator to find the remainder when the int is divided by 3
    int remainder = positiveInt % 3;
    System.out.println("remainer of 3: " + remainder);
    System.out.println("");

    // Use the modulo % operator to determine whether the number is even
    // (A number is even if it has a remainder of zero when divided by 2)
    // Use an if-else to print "Even" if the number is even and "Odd"
    // if the number is odd.
    if (positiveInt % 2 == 0) {
      System.out.println("Even");
    } else {
      System.out.println("Odd");
    }
    System.out.println("");

    // Divide the number by another number using integer division
    int num = positiveInt / 3;
    System.out.println("(7 / 3): " + num);
    System.out.println("");

    /*
     * Reminder!
     * 
     * When dividing ints, the result is rounded down.
     * Example: 
     * 7 / 3 = 2 when performing int division
     */

  }
}
