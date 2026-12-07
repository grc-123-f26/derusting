import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListPractice {
    public static void main(String[] args) {
        // Create an empty ArrayList assigned to a List variable
        List<String> names = new ArrayList<>();

        // Add 3 elements
        names.add("Ali");
        names.add("Omar");
        names.add("Sara");

        // Print the element at index 1
        System.out.println(names.get(1));

        // Replace the element at index 1
        names.set(1, "Ahmed");

        // Insert a new element at index 0
        names.add(0, "Elham");

        // Check whether the list contains a certain String
        System.out.println(names.contains("Ali"));

        // Print each index and value using a traditional for loop
        for (int i = 0; i < names.size(); i++) {
            System.out.println(i + ": " + names.get(i));
        }

        // Sort the list
        Collections.sort(names);

        // Print each value using a for-each loop
        for (String name : names) {
            System.out.println(name);
        }
    }
}