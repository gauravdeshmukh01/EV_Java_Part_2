import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        MathOp incr =  x -> x + 1;
        int res = incr.operation(10);
        System.out.println("result is " + res);

        MathOp newLambda =  num -> num * 2;
        System.out.println("new lambda working " + newLambda.operation(20));

        newLambda = incr;
        System.out.println("new lambda working with new " + newLambda.operation(30));

        List<Integer> numbers = Arrays.asList(11,34,52,1,5,2);
        Collections.sort(numbers, (a,b) -> a - b);
        System.out.println("sorted numbers " + numbers);
    }
}


interface MathOp {
    int operation(int x);
}
