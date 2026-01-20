// Interface can have default methods

// Interface can have static methods

// Default method is called using object

// Static method is called using interface name

// Static method cannot be called using object

// Interface reference can hold class object

//MyLogger.java

import java.util.Scanner;

// class implementing interface
class App implements MyLogger {

    // normal instance method
    void process() {

        // taking input from user
        Scanner sc = new Scanner(System.in);
        String msg = sc.next();

        // calling static method using interface name
        if (MyLogger.isValid(msg)) {
            printLog(msg);   // calling default method
        }
    }

    public static void main(String[] args) {

        // interface reference, class object
        MyLogger myLogger = new App();

        // calling default method
        myLogger.printLog("hello");

        // ❌ not allowed
        // myLogger.isValid("hi");
        // static method can be called using interface name only

        // creating object of class
        App app = new App();
        app.process();
    }
}
