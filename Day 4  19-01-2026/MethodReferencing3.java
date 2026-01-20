// functional interface
interface I1 {

    // abstract method
    void add(int a, int b);
}


// normal class
class Test {

    // constructor
    Test() {
        System.out.println("Running test...");
    }

    
    // parameterized constructor
    Test(String msg) {
        System.out.println("Running test... " + msg);
    }


    // normal method
    void show() {
        System.out.println("hello show");
    }
}


// functional interface for object reference
interface I3 {

    // abstract method
    Test getTestInstance();
}

interface I4 {
    public Test getTestInstance(String s1);
}


public class MethodReferencing3 {

    // static method
    public static void sum(int n1, int n2) {
        System.out.println("Sum of given no is " + (n1 + n2));
    }

    public static void main(String[] args) {

        // lambda expression
        I1 i1 = (int a, int b) ->
                System.out.println("sum is :" + (a + b));
        i1.add(10, 20);

        // method reference (static method)
        I1 i2 = MethodReferencing3::sum;
        i2.add(100, 200);

        // constructor reference classname :: new
        // constructor reference is used to create a new object using functional interface
        // it replace the lambda expression in constructor call
        // commonly used with Supplier and Function

        // constructor (object) reference
        // className :: new
        I3 i3 = Test::new;

        // creating object using constructor reference
        Test t = i3.getTestInstance();

        // calling method of created object
        t.show();

        // constructor reference (parameterized)
        // interface method argument matches constructor argument
        I4 i4 = Test::new;

        // creating object using parameterized constructor reference
        Test t2 = i4.getTestInstance("from constructor reference");
        t2.show();
    }
}
