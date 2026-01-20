public class OverridingDemo1 {

    void show() {
        System.out.println("Hello show of parent");
    }

    public static void main(String[] args) {
        OverridingDemo1 od = new OverridingDemo1();
        Child c = new Child();
        OverridingDemo1 od2 = new Child();

        od.show();
        c.show();
        od2.show();
    }
}

class Child extends OverridingDemo1 {

    void show() {
        System.out.println("Hello show of child");
    }
}
