// abstraction: hiding internal details and showing only functionality to the user
// possible using abstract class or interface
// static and default to give method definitions inside interface
// abstract class is class with abstract methods (without body) and non-abstract methods (with body)
// we cannot create object of abstract class
//// abstract class can have constructors and static methods
/// abstract class can have 

// abstraction : hiding of data
// showing relevant data to the user
// abstract classes : 0% to 100% abstraction
// interface : before java 8 = 100%
// static and default are used to give method definition inside interface
// abstract class is class with abstract method
// we cannot create object of abstract classes
// if class has abstract method, class should be abstract
// abstract method : method with declaration without definition (incomplete method)

public abstract class Abstractiondemo {

    // constructor of abstract class
    Abstractiondemo(String msg) {
        System.out.println("Abstract class constructor " + msg);
    }

    // concrete method
    void show() {
        System.out.println("Hello calc");
    }

    // abstract method
    abstract int add(int x, int y);
}
