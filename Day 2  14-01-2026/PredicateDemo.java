import java.util.function.Predicate;
import java.util.List;


public class PredicateDemo {

    public static void main(String[] args) {

        Predicate<Integer> multFive = num -> num % 5 == 0;

        System.out.println("Is 10 a multiple of 5? " + multFive.test(10)); // true
        System.out.println("Is 7 a multiple of 5? " + multFive.test(7));   // false



        List<Integer> numberList = List.of(11, 22, 33, 44, 66);

        numberList.stream()
                  .filter(n -> n % 2 == 0)
                  .forEach(n -> System.out.println(n));



        // and()     logical and
        // or        logical or
        // negate    logical not

        Predicate<Integer> minValidAge = ( n) -> n > 17;
        Predicate<Integer> maxValidAge = ( n) -> n < 61;
        Predicate<Integer> validAge = minValidAge.and(maxValidAge);

        System.out.println(validAge.test(12));
        System.out.println(validAge.test(54));

        
    }
}
