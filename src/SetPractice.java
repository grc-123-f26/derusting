public class Person {
    // Instance variables
    public String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Return the person's name and age
    @Override
    public String toString() {
        return name + ", age " + age;
    }

    // Return the birth year without printing
    public int birthYear(int currentYear) {
        return currentYear - age;
    }

    public static void main(String[] args) {
        // Create the first person
        Person first = new Person("Elham", 20);

        // Create a different person
        Person second = new Person("Ali", 22);

        // Print the first person
        System.out.println(first);

        // Print the second person
        System.out.println(second);

        // Store the first person's name in a local variable
        String firstName = first.name;

        // Store the first person's birth year in a local variable
        int year = first.birthYear(2026);

        // Print the birth year separately
        System.out.println(year);
    }
}