// Base class
class Base {

    public void fun() {
        System.out.println("Fun in base class");
    }
}

// Derived class
class Derived extends Base {

    // overridden method
    public void fun() {
        System.out.println("Fun in derived");
    }

    // child specific method
    public void fun1() {
        System.out.println("Fun1 in child class");
    }
}

// Main class
public class Test6 {
    public static void main(String[] args) {

        Base j = new Base();      // base object
        Base j1 = new Derived();  // base reference, derived object

        // at a time use one object either j or j1

        j.fun();     // calls base class fun()

        j1.fun();    // calls derived class fun() (runtime polymorphism)

        // j1.fun1(); // ❌ not allowed (reference type is Base)

        // downcasting to access child method
        ((Derived) j1).fun1();
    }
}
