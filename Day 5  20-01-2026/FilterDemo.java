import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
// import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FilterDemo {

    public static void main(String[] args) {

        List<Integer> numberList = Arrays.asList(10, 12, 31, 32, 44, 55);
        
        List<Integer> evenList = new ArrayList<Integer>();

        // method 1: Using traditional for loop, no use of Stream
        //     for (int num : numberList) {
        //         if (num % 2 == 0)
        //             evenList.add(num);
        //     }

        // System.out.println(evenList);


        // // method 2: Using Stream filter with lambda expression
        // numberList.stream()
        //         .filter(n -> n % 2 == 0)
        //         .forEach(n -> System.out.println(n));    //Collection stores data → Stream processes data → Terminal gives result

        // method 3: Using Stream filter with explicit data type in lambda expression
        numberList.stream()
                .filter((Integer n) -> n % 2 == 0)
                .forEach(System.out::println);

        // method 4: Using Stream filter and collect to create a new List
        evenList = numberList.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(evenList);

    }

}