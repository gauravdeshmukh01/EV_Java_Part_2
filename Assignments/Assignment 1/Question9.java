import java.util.function.Predicate;

public class Question9 {
    public static void main(String[] args) {
        Predicate<String> isEmpty = s -> s.isEmpty();

        System.out.println(isEmpty.test(""));
        System.out.println(isEmpty.test("Gaurav"));
    }
}
