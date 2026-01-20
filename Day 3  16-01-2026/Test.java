// Using this() Constructor Chaining,  we can call one constructor from another constructor in the same class.

class Demo {

    // 1. Default constructor
    Demo() {
        System.out.println("1. Default constructor called");
    }

    // 2. One int argument constructor
    Demo(int i) {
        this(); // calls default constructor
        System.out.println("2. One int arg constructor called");
    }

    // 3. One String argument constructor
    Demo(String s) {
        this(10); // calls int constructor
        System.out.println("3. One String arg constructor called");
    }

    // 4. Two int argument constructor
    Demo(int i, int j) {
        this("hello"); // calls String constructor
        System.out.println("4. Two int arg constructor called");
    }
}

// Main class
public class Test {
    public static void main(String[] args) {

        // Calling the last constructor
        new Demo(1, 2);
    }
}
