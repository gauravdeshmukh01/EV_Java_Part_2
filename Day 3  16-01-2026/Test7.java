// Base class
class Base {

    void fun() {
        System.out.println("fun in base");
    }

    void base() {
        System.out.println("base()");
    }
}

// -------- Child 1 --------
class Child1 extends Base {

    void fun() {
        System.out.println("fun in child1");
    }

    void child1() {
        System.out.println("child1()");
    }
}

// -------- Child 2 --------
class Child2 extends Base {

    void fun() {
        System.out.println("fun in child2");
    }

    void child2() {
        System.out.println("child2()");
    }
}

// Main class
public class Test7 {
    public static void main(String[] args) {

        // array of base class references
        Base[] arr = new Base[3];

        arr[0] = new Base();
        arr[1] = new Child1();
        arr[2] = new Child2();

        // loop through array
        for (Base obj : arr) {

            // common method (runtime polymorphism)
            obj.fun();   // base(), child1(), child2()

            // calling child specific methods using instanceof
            if (obj instanceof Child1) {
                ((Child1) obj).child1();
            }
            else if (obj instanceof Child2) {
                ((Child2) obj).child2();
            }
            else {
                obj.base();
            }
        }
    }
}
