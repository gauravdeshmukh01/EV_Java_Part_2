public class Question2 {
    public static void main(String[] args) {
        AddNumbers sum = (a, b) -> a + b;
        System.out.println("Addition is: " + sum.add(5, 10));
    }
}

@FunctionalInterface
interface AddNumbers {
    int add(int a, int b);
}
