public class SingletonDemo2 {

    // demo for lazy initialization
    private static SingletonDemo2 instance;

    private SingletonDemo2() {
    }

    public static SingletonDemo2 getMyObject() {
        if (instance == null) {
            instance = new SingletonDemo2();
        }
        return instance;
    }

    // thread safe singleton
    public static synchronized SingletonDemo2 getMyObject1() {
        if (instance == null) {
            instance = new SingletonDemo2();
        }
        return instance;
    }

    public static void main(String[] args) {

        SingletonDemo2 obj1 = SingletonDemo2.getMyObject();
        SingletonDemo2 obj2 = SingletonDemo2.getMyObject();

        // equals() → java.lang == → java.lang.Object.equals()
        if (obj1.equals(obj2)) {
            System.out.println("Same object");
        }
        else {
            System.out.println("Different object");
        }
    }
}
