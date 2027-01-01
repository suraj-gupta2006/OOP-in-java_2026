package Unit8;
/*
Lab 6: Optional Class
Question
Create a method findEmployeeById(int id) that returns an
Optional<Employee> from a list. In main, demonstrate:

Using ifPresent() to handle a present employee.
Using orElseThrow() to throw a custom exception when the employee is not
found.
 */
import java.util.*;

class Employee {
    private int id;
    private String name;

    public int getId() {
        return id;
    }

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() { return name; }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }
}

public class OptionalDemo {
    private static List<Employee> employees = Arrays.asList(
            new Employee(1, "Sharat"),
            new Employee(2, "Sujan"),
            new Employee(3, "Isha")
    );

    public static Optional<Employee> findEmployeeById(int id) {
        return employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst();
    }

    public static void main(String[] args) {
        System.out.println("Suraj Gupta");
        // Present case
        Optional<Employee> emp1 = findEmployeeById(2);
        emp1.ifPresent(emp -> System.out.println("Found: " + emp));

        // Absent case
        Optional<Employee> emp2 = findEmployeeById(99);
        try {
            Employee e = emp2.orElseThrow(() -> new RuntimeException("Employee not found!"));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
