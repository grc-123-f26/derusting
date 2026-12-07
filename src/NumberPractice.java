public class NumberPractice {
  public static void main(String args[]) {
    // Create a float with a negative value and assign it to a variable

    // Create an int with a positive value and assign it to a variable

    // Use the modulo % operator to find the remainder when the int is divided by 3

    // Use the modulo % operator to determine whether the number is even
    // (A number is even if it has a remainder of zero when divided by 2)
    // Use an if-else to print "Even" if the number is even and "Odd"
    // if the number is odd.

    // Divide the number by another number using integer division

    /*
     * Reminder!
     * 
     * When dividing ints, the result is rounded down.
     * Example: 
     * 7 / 3 = 2 when performing int division
     */

    float decimalNum = -5.1f;
    System.out.println("Float num " + decimalNum);

    int num = 4;

    int remainder = num % 3;
    System.out.println("Remainder is " + remainder);

    if(num % 2 == 0)
    {
      System.out.println("Even");
    }
    else
    {
      System.out.println("Odd");
    }

    int division = num / 2;
    System.out.println("The result of the division is " + division); 
  }
}
