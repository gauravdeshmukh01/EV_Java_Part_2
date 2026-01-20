// (Object created when class is loaded)
// Eager Singleton example

class EagerSingleton {

    // Object created immediately
    private static EagerSingleton instance = new EagerSingleton();

    // Private constructor
    private EagerSingleton() {
        System.out.println("EagerSingleton object created");
    }

    // Always returns same object
    public static EagerSingleton getInstance() {
        return instance;
    }

    // Normal method
    public void show() {
        System.out.println("Inside EagerSingleton show()");
    }
}

public class EagerTest {
    public static void main(String[] args) {

        EagerSingleton s1 = EagerSingleton.getInstance();
        s1.show();

    }
}
