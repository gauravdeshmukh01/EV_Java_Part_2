// super to access parent class method

// class Jan_16_6_Base {

//     public void fun() {
//         System.out.println("fun in the base");
//     }
// }

// class Jan_16_6_Der extends Jan_16_6_Base {

//     public void fun() {

//         super.fun(); // call parent class fun()
//         this.fun1(); // call fun1() of same class

//         System.out.println("fun in derived");
//     }

//     public void fun1() {
//         System.out.println("fun1 in derived");
//     }
// }

// public class Jan_16_6 {
//     public static void main(String[] args) {

//         new Jan_16_6_Der().fun();
//     }
// }

// ******************************************************************************* //

// super to access parent class variable

// class Jan_16_6_Base {

//     int x = 10;

// }
// class Jan_16_6_Der extends Jan_16_6_Base {

//     int x = 20;

//     public void show() {

//         System.out.println("x in base: " + super.x); // access base class variable
//         System.out.println("x in derived: " + this.x); // access derived class variable    or only x

//     }
// }
// public class Jan_16_6 {
//     public static void main(String[] args) {

//         new Jan_16_6_Der().show();
//     }
// }


// ******************************************************************************* //


// super to call parent class constructor

// package PDA;

// /* ================= BASE CLASS ================= */
// class Jan_16_8_Base {

//     // Base default constructor
//     Jan_16_8_Base() {
//         System.out.println("Base class default constructor");
//     }

//     // Base int constructor
//     Jan_16_8_Base(int i) {
//         this(); // calls base default constructor
//         System.out.println("Base class one int arg constructor");
//     }
// }

// /* ================= DERIVED CLASS ================= */
// class Jan_16_8_Der extends Jan_16_8_Base {

//     // Derived int constructor
//     Jan_16_8_Der(int i) {
//         super(i); // calls base int constructor
//         System.out.println("Derived class one int arg constructor");
//     }
// }

// /* ================= MAIN CLASS ================= */
// public class Jan_16_8 {

//     public static void main(String[] args) {
//         new Jan_16_8_Der(10);
//     }
// }