import java.util.function.Predicate;

public class Question3 {
    public static void main(String[] args) {
        Predicate<Integer> check = num -> num % 2 == 0;

        if (check.test(8)) {
            System.out.println("Number is Even");
        } else {
            System.out.println("Number is Odd");
        }
    }
}
