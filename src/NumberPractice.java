public class NumberPractice {
  public static void main(String args[]) {
    // Create a float with a negative value and assign it to a variable
    float negativeFloat = -3.75f;
    System.out.println("Negative float: " + negativeFloat);

    // Create an int with a positive value and assign it to a variable
    int number = 17;
    System.out.println("Positive int: " + number);

    // Use the modulo % operator to find the remainder when the int is divided by 3
    int remainder = number % 3;
    System.out.println(number + " % 3 = " + remainder);

    // Use the modulo % operator to determine whether the number is even
    // (A number is even if it has a remainder of zero when divided by 2)
    // Use an if-else to print "Even" if the number is even and "Odd"
    // if the number is odd.
    if (number % 2 == 0) {
      System.out.println("Even");
    } else {
      System.out.println("Odd");
    }

    // Divide the number by another number using integer division
    int quotient = number / 5;
    System.out.println(number + " / 5 = " + quotient);

    /*
     * Reminder!
     *
     * When dividing ints, the result is rounded down.
     * Example:
     * 7 / 3 = 2 when performing int division
     */

  }
}
