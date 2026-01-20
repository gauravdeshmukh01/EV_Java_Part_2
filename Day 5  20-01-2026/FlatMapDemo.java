import java.util.Arrays;
import java.util.List;

public class FlatMapDemo {

    public static void main(String[] args) {
        
        List<List<Integer>> nlist = List.of(
            List.of(1,2),
            List.of(3,4),
            List.of(5,6)
        );

        System.out.println(nlist);

        // simple map 
        nlist.stream().map(l -> l.stream()).forEach(System.out::println);

        // flatMap
        //nlist.stream().flatMap(List::stream).forEach(System.out::println);


        List<String> sent = List.of("Hello Class", "We are learning stream api", "enjoy learning");

        sent.stream()
            .flatMap((String s) -> Arrays.stream(s.split("")))
            .forEach(System.out::println);


        // flapmap using distinct 
        List<List<String>> names = List.of(
        List.of("aayush", "chirag"),
        List.of("nazia", "soham"),
        List.of("soham", "aayush")
        );

        names.stream()
                .flatMap(List::stream)
                .distinct()
                .forEach(System.out::println);

    }
    
}
