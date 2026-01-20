import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo1 {

    public static void main(String[] args) {

        // Creating a list of names
        List<String> names = Arrays.asList(
                "aayush shukla",
                "swati saxena",
                "karthik chori"
        );

        // Creating an empty list to store uppercase names
        List<String> uppercaseNames = new ArrayList<>();

        // Stream is created from names list
        // map() converts each name to uppercase
        // forEach() prints each converted name
        names.stream()
                .map((name) -> name.toUpperCase())
                .forEach(System.out::println);

        // Stream is created again from names list
        // map() converts each name to uppercase
        // collect() stores result into a new List
        uppercaseNames = names.stream()
                .map((name) -> name.toUpperCase())
                .collect(Collectors.toList());

        // Printing original collection (unchanged)
        System.out.println("Original collection: " + names);

        // Printing collection after stream processing
        System.out.println("Collection after processing: " + uppercaseNames);
        

        // to print length of each name with original name
        names.stream()
                .map((name) -> name + " : " + name.length())
                .forEach(System.out::println);
    }
}

