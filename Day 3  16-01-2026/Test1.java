// create class but user cannot create the object of this class?

// make constructor as private

// Edit code to create only single object of that class.


class Single {

    // single static object
    private static Single obj = new Single();

    // private constructor (user cannot create object)
    private Single() {
        System.out.println("cannot create object");
    }

    // method to get the single object
    public static Single getObject() {
        return obj;
    }

    public void show() {
        System.out.println("finally singleton object created");
    }
}

public class Test1 {
    public static void main(String[] args) {

        Single s1 = Single.getObject();
        Single s2 = Single.getObject();
        s1.show();

        System.out.println(s1 == s2); // true (only one object)
    }
}
