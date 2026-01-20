// functional interface
// contains only one abstract method
interface I1 {

    // abstract method
    void add(int a, int b);
}

public class MethodReferencing2 {

    // static method
    // same signature as interface method
    public static void sum(int n1, int n2) {
        System.out.println("Sum of given no is " + (n1 + n2));
    }

    public static void main(String[] args) {

        // using lambda expression
        I1 i1 = (int a, int b) ->
                System.out.println("sum is :" + (a + b));

        i1.add(10, 20);

        // using method reference
        // className :: staticMethodName
        I1 i2 = MethodReferencing2::sum;

        i2.add(100, 200);
    }
}
