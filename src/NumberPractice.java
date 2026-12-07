public class NumberPractice {
    public static void main(String[] args) {
        // Create a float with a negative value
        float decimal = -5.5f;

        // Create an int with a positive value
        int number = 10;

        // Find the remainder when divided by 3
        int remainder = number % 3;
        System.out.println(remainder);

        // Check whether the number is even or odd
        if (number % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        // Use integer division
        int result = number / 3;
        System.out.println(result);
    }
}
