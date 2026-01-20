import java.io.IOException;

public class OverridingDemo2 {

    // instance variable of parent
    int x = 10;

    // parent method throwing checked exception
    void show() throws Exception {
        System.out.println("Hello show of parent");
    }

    // static method of parent
    static void display() {
        System.out.println("Hello display of parent");
    }

    public static void main(String[] args) throws Exception {

        // object creation
        OverridingDemo2 od = new OverridingDemo2();
        Child c = new Child();
        OverridingDemo2 od2 = new Child(); // up casting

        // ---------------------------
        // METHOD OVERRIDING
        // depends on OBJECT (runtime)
        // ---------------------------
        od.show();     // parent method
        c.show();      // child method
        od2.show();    // child method (runtime polymorphism)

        // ---------------------------
        // VARIABLE HIDING
        // depends on REFERENCE (compile time)
        // ---------------------------
        System.out.println("value of x through child c      : " + c.x);
        System.out.println("value of x through parent od   : " + od.x);
        System.out.println("value of x through parent od2  : " + od2.x);

        // ---------------------------
        // STATIC METHOD HIDING
        // depends on REFERENCE
        // ---------------------------
        od.display();    // parent display
        c.display();     // child display
        od2.display();   // parent display
    }
}

// child class
class Child extends OverridingDemo2 {

    // instance variable of child (variable hiding)
    int x = 20;

    // overriding method
    // parent throws Exception
    // child throws child exception (IOException) → allowed
    @Override
    public void show() throws IOException {
        System.out.println("Hello show of child");
    }

    // static method hiding (not overriding)
    static void display() {
        System.out.println("Hello display of child");
    }
}
