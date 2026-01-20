import java.util.Comparator;
import java.util.List;


class Employee {

    // Data members
    String name;
    int salary;

    // Constructor
    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getter method for salary
    int getSalary() {
        return salary;
    }
}

public class SortStreamDemo {
    
    public static void main(String[] args) {
        List<Integer> orders = List.of(300, 100, 400, 200, 500, -34, -10, 0);
        
        // Sorting orders in natural (ascending) order
        System.out.println("Orders in ascending order:");
        orders.stream()
              .sorted()
              .forEach(System.out::println);

        // Sorting orders in reverse (descending) order using reverseOrder() and comparator
        System.out.println("Orders in descending order:");
        orders.stream()
            .sorted(Comparator.reverseOrder())
            .forEach(System.out::println);    
            
            
        // Creating an immutable list of Employee objects
        List<Employee> employeeList = List.of(
                new Employee("aayush", 50000),
                new Employee("Pankaj", 20000),
                new Employee("Rahul", 75000)
        );

        // Stream is created from employeeList
        // sorted() is used for custom sorting
        // Comparator.comparing(Employee::getSalary) sorts employees by salary (ascending)
        // forEach() prints salary and name of each employee
        employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .forEach((employee) ->
                        System.out.println(employee.salary + " " + employee.name));

    }
}
