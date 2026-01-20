import java.util.Arrays;
import java.util.List;

public class DistinctLimitCountDemo {

    public static void main(String[] args) {

        // Creating a list of names (with duplicate values)
        List<String> names = Arrays.asList(
                "aayush", "swati", "karthik",
                "aayush", "swati", "rahul"
        );

        // distinct() removes duplicate elements
        // forEach() prints each unique element
        names.stream()
                .distinct()
                .forEach(System.out::println);

        // Printing message before count
        System.out.print("Count count elements: ");

        // distinct() removes duplicates
        // count() returns number of unique elements
        long count = names.stream()
                .distinct()
                .count();

        // Printing count of unique elements
        System.out.println("Number count items " + count);

        // Printing message before limit
        System.out.println("Limit restrict stream size");

        // limit(2) allows only first 2 elements of stream
        names.stream()
                .limit(2)
                .forEach(System.out::println);

        // limit(2) + distinct()
        // First restricts stream to 2 elements
        // Then removes duplicates (if any)
        names.stream()
                .limit(2)
                .distinct()
                .forEach(System.out::println);
    }
}
