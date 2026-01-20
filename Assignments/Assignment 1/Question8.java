public class Question8 {
    public static void main(String[] args) {
        MaxFinder getMax = (num1, num2) -> num1 > num2 ? num1 : num2;
        int res = getMax.compare(12, 15);
        System.out.println(res + " is greater");
    }
}

@FunctionalInterface
interface MaxFinder {
    int compare(int num1, int num2);
}
