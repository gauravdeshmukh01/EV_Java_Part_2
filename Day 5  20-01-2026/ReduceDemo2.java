import java.util.Arrays;
import java.util.List;

public class ReduceDemo2 {

    public static void main(String[] args) {

        // Creating a list of order amounts (with duplicates)
        List<Integer> orders = List.of(
                100, 200, 300, 100, 400,
                200, 500, 100, 200, 400, 500
        );

        // Stream is created from orders list
        // distinct() removes duplicate order amounts
        // limit(5) restricts stream to first 5 unique elements
        // toArray() converts stream into Integer array
        Integer[] topFiveOrders = orders.stream()
                .distinct()                                 // it is intermediate operation
                .limit(5)                          // it is intermediate operation
                .toArray(Integer[]::new);

                                                        // count, reduce , toArray are terminal operations

        // Counting number of top orders
        long orderCount = Arrays.stream(topFiveOrders).count();

        // reduce() is used to calculate total amount of top orders
        int totalAmount = Arrays.stream(topFiveOrders)
                .reduce(0, Integer::sum);

        // Printing top five orders
        System.out.println("Top five orders " + Arrays.toString(topFiveOrders));

        // Printing number of top orders
        System.out.println("No of top orders " + orderCount);

        // Printing total price of top orders
        System.out.println("Price of top orders " + totalAmount);
    }
}
