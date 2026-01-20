import java.util.List;

public class StreamMatchDemo {

    public static void main(String[] args) {

        List<String> names = List.of("chitu", "pintu", "pappu");

        // anyMatch() return true if any element matches the condition -- terminal operation
        // Short circuit : it will stop once condition is matched
        boolean checkName = names.stream()
                .anyMatch((name) -> name.equals("pintu"));
        System.out.println("Name is present " + checkName);

        List<Integer> orders = List.of(10, 50, 99, -5, -10, 40);

        boolean haveOrderAbove75 = orders.stream()
                .anyMatch((order) -> order > 75);
        System.out.println("Order above is present " + haveOrderAbove75);

        // allMatch() return true if all elements satisfy condition  -- terminal operation
        // Short circuit : it will stop once condition is false
        List<Integer> nlist = List.of(10, 50, 99, 40);

        boolean allpos = nlist.stream()
                .allMatch((n) -> n > 0);
        System.out.println("All number are positive " + allpos);

        List<Integer> nlist1 = List.of(10, 50, 99, 40, -5);

        boolean allpos1 = nlist1.stream()
                .allMatch((n) -> n > 0);
        System.out.println("All number are positive " + allpos1);
    }
}
