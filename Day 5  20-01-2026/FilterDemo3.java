import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Account {

    // Data members
    int accountNumber;
    String accountHolderName;
    int amount;

    // Constructor to initialize Account object
    public Account(int accountNumber, String accountHolderName, int amount) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.amount = amount;
    }
}

public class FilterDemo3 {

    // Method to create list of Account objects
    static List<Account> accountCreation(int n, Scanner scanner) {

        List<Account> accountDetails = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            System.out.println("Enter account number:");
            int accountNo = scanner.nextInt();

            System.out.println("Enter account holder name:");
            String name = scanner.next();

            System.out.println("Enter amount:");
            int amount = scanner.nextInt();

            // Creating Account object and adding to list
            accountDetails.add(new Account(accountNo, name, amount));
        }

        return accountDetails;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of users:");
        int noOfUsers = sc.nextInt();

        // Creating list of accounts
        List<Account> accountDetails = accountCreation(noOfUsers, sc);

        // Stream operation to filter accounts with amount < 10000
        // and print account holder names
        accountDetails.stream()
                .filter(( user) -> user.amount < 10000)
                .forEach(( invalidUser) ->
                        System.out.println(invalidUser.accountHolderName));
    }
}
