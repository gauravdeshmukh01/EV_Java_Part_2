import java.util.function.Function;

public class Question4 {
    public static void main(String[] args) {
        Function<String, Integer> strLength = s -> s.length();
        String testStr = "Gaurav";
        System.out.println("Length of String " + testStr + " is " + strLength.apply(testStr));
    }
}
