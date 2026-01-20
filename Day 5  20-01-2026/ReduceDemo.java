import java.util.Arrays;
import java.util.List;

public class ReduceDemo {

    public static void main(String[] args) {

        // Creating a list of integers
        List<Integer> numbers = List.of(10, 20, 30, 40);

        // reduce() combines all elements into a single result
        // Here, Integer::sum adds all elements
        int sum = numbers.stream()
                .reduce(0, Integer::sum);

        // Printing sum of list elements
        System.out.println("Sum of list elements = " + sum);

        // reduce() used to find minimum value
        // Integer::min compares elements and returns the smallest
        int min = numbers.stream()
                .reduce(Integer.MAX_VALUE, Integer::min);

        // Printing minimum value
        System.out.println("Min value is " + min);


        // reduce() to concatenate strings from a list
        List<String> words = List.of("hello", "class", "good", "afternoon", "!!");

        String sent = words.stream()
            .reduce("*", (String a, String b) -> a + " " + b);

        System.out.println(sent);


        // object array convert stream into array
        Object[] arr = numbers.stream().toArray();
        System.out.println("Object Array " + Arrays.toString(arr));

        // typed array
        Integer[] intArr = numbers.stream().toArray(Integer[]::new);
        System.out.println("Typed array " + Arrays.toString(intArr));

        // Primitive array
        int[] intarr = numbers.stream()
                .mapToInt(Integer::intValue)
                .toArray();
        System.out.println("Primitive array " + Arrays.toString(intarr));


        

    }
}
