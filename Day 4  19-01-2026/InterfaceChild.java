// interface Demo
// interface can have variables (public static final by default)
// interface methods are abstract by default
// Interface supports multiple inheritance

// Interface variables are public static final

// Interface methods are abstract

// Class must implement all interface methods

// Object is created of class, not interface



// public interface InterfaceDemo {

//     // public static final variable
//     int v = 2025;

//     // abstract method
//     void show();
// }


// // second interface
// interface Interface2 {

//     // abstract method
//     void run();
// }


// // class implementing multiple interfaces
// // multiple inheritance is possible using interface
// class Child1 implements InterfaceDemo, Interface2 {

//     // implementing show() method
//     public void show() {
//         System.out.println("hell show");
//     }

//     // implementing run() method
//     public void run() {
//         System.out.println("Hello run");
//     }

//     public static void main(String[] args) {

//         // creating object of child class
//         Child1 c = new Child1();

//         // calling interface methods
//         c.show();
//         c.run();
//     }
// }









// InterfaceDemo interface
// interface variables are public static final by default
// interface methods are public abstract by default
public interface InterfaceDemo {

    // constant variable
    int y = 2025;

    // abstract method
    void show();

    // default method (Java 8 feature)
    public default void msg() {
        System.out.println("default msg from interface 1");
    }
}


// second interface
interface Interface2 {

    // abstract method
    void run();

    // default method with same name as in InterfaceDemo
    public default void msg() {
        System.out.println("hello default msg from interface 2");
    }
}


// class implementing multiple interfaces
class InterfaceChild implements InterfaceDemo, Interface2 {

    // implementing show() method
    public void show() {
        System.out.println("hell show");
    }

    // implementing run() method
    public void run() {
        System.out.println("Hello run");
    }

    // overriding default method to resolve ambiguity
    @Override
    public void msg() {

        // calling default method of InterfaceDemo
        InterfaceDemo.super.msg();

        // calling default method of Interface2
        Interface2.super.msg();

        // child class own implementation
        System.out.println("hello default msg from child");
    }

    public static void main(String[] args) {

        // creating object of child class
        InterfaceChild c = new InterfaceChild();

        // calling methods
        c.show();
        c.run();
        c.msg();
    }
}
