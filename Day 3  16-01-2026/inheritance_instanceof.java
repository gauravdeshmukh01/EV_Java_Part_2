
// class Jan_16_12_Base {
// }

// class Jan_16_12_Der extends Jan_16_12_Base {
// }

// public class Jan_16_12 {

//     public static void main(String[] args) {

//         Jan_16_12_Der der = new Jan_16_12_Der();

//         if (der instanceof Jan_16_12_Der)
//             System.out.println("Object of Der class");
//         else
//             System.out.println("Not an object of Der class");

//         if (der instanceof Jan_16_12_Base)
//             System.out.println("Object of Base class");
//         else
//             System.out.println("Not an object of Base class");

//         if (der instanceof Object)
//             System.out.println("Object of Base class");
//         else
//             System.out.println("Not an object of Base class");
//     }
// }


// Base class
class Base {
}

// Derived class
class Child extends Base {
}

// Main class
public class inheritance_instanceof {
    public static void main(String[] args) {

        Child c = new Child(); // create object of Child

        // check if object is Child
        if (c instanceof Child)
            System.out.println("Object of Child class");
        else
            System.out.println("Not an object of Child class");

        // check if object is Base
        if (c instanceof Base)
            System.out.println("Object of Base class");
        else
            System.out.println("Not an object of Base class");

        // check if object is Object
        if (c instanceof Object)
            System.out.println("Object of Object class");
        else
            System.out.println("Not an object of Object class");
    }
}
