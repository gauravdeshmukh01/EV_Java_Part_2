import java.util.Scanner;

// interface with default and static methods
public interface MyLogger {

    // default method
    // default methods can have body (Java 8 feature)
    default void printLog(String msg) {
        System.out.println("Log: " + msg);
    }

    // static method
    // static methods belong to interface only
    static boolean isValid(String msg) {
        return msg != null && !msg.isEmpty();
    }
}
