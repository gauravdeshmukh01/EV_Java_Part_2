import java.util.function.Consumer;

public class Question5 {
    public static void main(String[] args) {
        Consumer<String> consumer = s ->
                System.out.println("The Message in Uppercase: " + s.toUpperCase());

        consumer.accept("Jay Shree Krishna");
    }
}
