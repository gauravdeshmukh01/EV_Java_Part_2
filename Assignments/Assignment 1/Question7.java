public class Question7 {
    public static void main(String[] args) {
        Square getSquare = num -> num * num;
        int res = getSquare.sqr(12);
        System.out.println("The square of number is " + res);
    }
}

@FunctionalInterface
interface Square {
    int sqr(int num);
}
