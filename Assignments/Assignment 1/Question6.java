import java.util.function.Supplier;

public class Question6 {
    public static void main(String[] args) {
        Supplier<Integer> random = () -> (int)(Math.random() * 100) + 1;
        System.out.println("The random number between 1 to 100 is: " + random.get());
    }
}
