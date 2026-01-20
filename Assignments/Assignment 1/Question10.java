public class Question10 {
    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        Calculator mul = (a, b) -> a * b;

        int res1 = add.operation(3, 4);
        int res2 = mul.operation(3, 4);

        System.out.println("Addition is: " + res1);
        System.out.println("Multiplication is: " + res2);
    }
}

@FunctionalInterface
interface Calculator {
    int operation(int a, int b);
}
