import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class ConsumerDemo {

    public static void main(String[] args) {

        Consumer<String> printMSg = s -> System.out.println(s);
        printMSg.accept("Hello, World!"); // prints "Hello, World!"


        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        numbers.forEach(n -> System.out.println(n * n)); // prints squares of numbers


        Consumer<Integer> square = n -> System.out.println("Square: " + (n * n));
        Consumer<Integer> cube = n -> System.out.println("Cube: " + (n * n * n));
        Consumer<Integer> divthree = n -> System.out.println("Divided by 3: " + (n / 3));

        square.andThen(cube).andThen(divthree).accept(5);



        Consumer<Integer> squareConsumer = number -> {
            int square1 = number * number;
            System.out.println("Square of " + number + " is: " + square1);
        };

        squareConsumer.accept(5); // prints "Square of 5 is: 25"
        squareConsumer.accept(10); // prints "Square of 10 is: 100"
  


        // for multiple parameters
        
        Consumer<Student> studentConsumer =
                student -> System.out.println(student.studentName + " : " + student.rollNo);

        studentConsumer.accept(new Student("Aayush", 1));


        BiConsumer<Integer, Integer> add =
                (n1, n2) -> System.out.println("sum is " + (n1 + n2));

        add.accept(10, 20);

    }
    
}
