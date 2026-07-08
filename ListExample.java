import java.util.ArrayList;
import java.util.List;

public class ListExample {
    public static void main(String[] args) {
        // Create a List
        List<String> fruits = new ArrayList<>();

        // Add elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");

        // Display the list
        System.out.println("Fruits: " + fruits);

        // Access an element
        System.out.println("First fruit: " + fruits.get(0));

        // Update an element
        fruits.set(1, "Mango");

        // Remove an element
        fruits.remove("Orange");

        // Iterate through the list
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // Size of the list
        System.out.println("List size: " + fruits.size());
    }
}