// passing current object as parameter using this keyword

// Class A (represents first object)
class A {

    // Constructor receives object of B
    A(B obj) {
        obj.call(this);                       // //2  passing current object to B
        System.out.println("A constructor finished"); // //7
    }

    // Method of class A
    public void show() {
        System.out.println("Inside A show()"); // //5
    }
}

// Class B (represents second object)
class B {

    // Method receives object of A
    public void call(A obj) {                  // //3
        obj.show();                            // //4  calling method of A
        System.out.println("Inside B call()"); // //6
    }
}

// Main class
public class Demo {
    public static void main(String[] args) {

        new A(new B());                        // //1  object creation & constructor call
        System.out.println("Main finished");   // //8
    }
}
