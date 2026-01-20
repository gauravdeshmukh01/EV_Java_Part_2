import java.util.Scanner;

// child class extending abstract class
class Calculator extends Abstractiondemo {

    // child class constructor
    Calculator() {
        super("Invoked from super constructor of child");
    }

    // implementation of abstract method
    int add(int x, int y) {
        return x + y;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // parent reference, child object
        Abstractiondemo obj = new Calculator();

        // calling concrete method of abstract class
        obj.show();

        System.out.println("enter x:");
        int n1 = sc.nextInt();

        System.out.println("enter y:");
        int n2 = sc.nextInt();

        int sum = obj.add(n1, n2);
        System.out.println("sum is " + sum);
    }
}
