// Parent class
class Parent {

    // Default constructor
    Parent() {
        System.out.println("Parent default constructor");
    }

    // One int argument constructor
    Parent(int i) {
        System.out.println("Parent one int arg constructor");
    }
}

// Child class
class Child extends Parent {

    // Default constructor
    Child() {
        super(); // calls Parent default constructor
        System.out.println("Child default constructor");
    }

    // One int argument constructor
    Child(int i) {
        super(i); // calls Parent int constructor
        System.out.println("Child one int arg constructor");
    }
}

// Main class
public class Test3 {
    public static void main(String[] args) {

        // Child c = new Child();          // base default, der default

        // Parent p = new Child();         // same as above

        Child c = new Child(10);           // base int, der int
    }
}
