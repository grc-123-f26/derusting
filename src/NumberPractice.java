import java.util.ArrayList;
import java.util.List;

public class NumberPractice {
  public static void main(String args[]) {
    // Create a float with a negative value and assign it to a variable
    float negativeFloat = -1.0F;
    System.out.println(negativeFloat);

    // Create an int with a positive value and assign it to a variable
    int positiveInt = 1;
    System.out.println(positiveInt);

    // Use the modulo % operator to find the remainder when the int is divided by 3
    double remainder = positiveInt % 3;
    System.out.println(remainder);

    // Use the modulo % operator to determine whether the number is even
    // (A number is even if it has a remainder of zero when divided by 2)
    // Use an if-else to print "Even" if the number is even and "Odd"
    // if the number is odd.
    List<Integer> numbers = new ArrayList<>();
    numbers.add(1);
    numbers.add(2);
    numbers.add(3);
    for (int num : numbers) {
      if (num % 2 == 0) {
        System.out.println("Even");
      } else {
        System.out.println("Odd");
      }
    }

    // Divide the number by another number using integer division
    for (int num : numbers) {
      System.out.println(num / 2);
    }

    /*
     * Reminder!
     * 
     * When dividing ints, the result is rounded down.
     * Example: 
     * 7 / 3 = 2 when performing int division
     */
  }
}
