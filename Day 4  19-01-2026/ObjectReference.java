import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

// normal class
class Test1 {

    // instance method
    void runTest(String testName) {
        System.out.println("Running test : " + testName);
    }
}

public class ObjectReference {

    public static void main(String[] args) {

        // Function interface
        // converts Integer to String using lambda
        Function<Integer, String> fn = n -> String.valueOf(n);

        // same conversion using method reference
        // String::valueOf is cleaner than lambda
        Function<Integer, String> fn1 = String::valueOf;

        // creating object of Test1
        Test1 test1 = new Test1();

        // creating list of test names
        List<String> testList = Arrays.asList("Test1", "Test2", "Test3");

        // object (instance) method reference
        // calls runTest() for each element in list
        testList.forEach(test1::runTest);
    }
}
