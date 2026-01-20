import java.util.HashMap;
import java.util.Random;
import java.util.function.Supplier;

public class SupplierDemo {

    public static void main(String[] args) {

        Supplier<String> supplier = () -> "Hello, World!";
        System.out.println(supplier.get());

        Supplier<Integer> randomSupplier = () -> new Random().nextInt(50);
        System.out.println(randomSupplier.get());


        Supplier<HashMap<String, String>> hmap = () -> new HashMap<>();
        HashMap<String, String> map = hmap.get();
        map.put("Gaurav", "Developer");
        System.out.println(map);

    }

}