// public class SingletonClass {

//     // private constructor to prevent other class to instantiate the class using constructor
//     private SingletonClass() {}
    
// }

public class SingletonEagerDemo {

    // eager initialization
    private static SingletonEagerDemo instance = new SingletonEagerDemo();

    private SingletonEagerDemo() {
    }

    public static SingletonEagerDemo getMyObject() {
        return instance;
    }

    public static void main(String[] args) {

        SingletonEagerDemo obj1 = SingletonEagerDemo.getMyObject();
        SingletonEagerDemo obj2 = SingletonEagerDemo.getMyObject();

        if (obj1.equals(obj2)) {
            System.out.println("Same object");
        } else {
            System.out.println("Different object");
        }
    }
}
