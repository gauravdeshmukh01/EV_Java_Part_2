// (Object created only when needed)
// Lazy Singleton example

class LazySingleton {

    // Object reference (not created yet)
    private static LazySingleton instance;

    // Private constructor (no external object creation)
    private LazySingleton() {
        System.out.println("LazySingleton object created");
    }

    // Object created only when getInstance() is called
    public static LazySingleton getInstance() {

        if (instance == null) {           // check first time
            instance = new LazySingleton();
        }
        return instance;
    }

    // Normal method
    public void show() {
        System.out.println("Inside LazySingleton show()");
    }
}

public class LazyTest {
    public static void main(String[] args) {

        LazySingleton s1 = LazySingleton.getInstance();
        s1.show();
    }
}
