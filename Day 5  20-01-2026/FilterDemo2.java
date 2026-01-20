import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterDemo2 {
    
    public static void main(String[] args) {

        // Creating a list of passwords
        List<String> passwordList = Arrays.asList(
                "aayush",
                "abc#12345",
                "abc.123456",
                "xyz12234567",
                "xyz123"
        );

        // Creating an empty list to store valid passwords
        List<String> validPasswords = new ArrayList<>();

        // Stream is created from passwordList
        // filter() checks the condition:
        // password length must be greater than 8 AND less than or equal to 16
        // collect() converts the stream result into a List
        validPasswords = passwordList.stream()
                .filter((String pass) -> pass.length() > 8 && pass.length() <= 16)
                .collect(Collectors.toList());

        // Printing the list of valid passwords
        System.out.println(validPasswords);


        // OR directly printing valid passwords using forEach
        passwordList.stream()
                .filter((String pass) -> pass.length() > 8 && pass.length() <= 16)
                .forEach(System.out::println);
    }

}
