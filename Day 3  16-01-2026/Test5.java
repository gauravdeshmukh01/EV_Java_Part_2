// Base (parent) class
class Base {

    // Method receives object of Child
    public void show(Child obj) {

        obj.display(); // call Child's method
        System.out.println("show() in Base class");
    }
}

// Derived (child) class
class Child extends Base {

    // Method of Child
    public void show() {

        // call Base class method and pass current object
        super.show(this);
    }

    // Another method of Child
    public void display() {
        System.out.println("display() in Child class");
    }
}

// Main class
public class Test5 {
    public static void main(String[] args) {

        Child c = new Child(); // create Child object
        c.show();              // start execution
    }
}
