//package Unit8;
//
//// Lab 5: Stream API
//// Question:
//// Given a list of Employee objects (id, name, department, salary),
//// use Stream API and lambda expressions to:
//// 1. Filter employees with salary greater than 50,000.
//// 2. Sort them by name.
//// 3. Collect the result into a new list.
//// 4. Print each employee.
//
//import java.util.*;
//import java.util.stream.Collectors;
//
//// Employee class represents employee details
//class Employee1 {
//
//    private int id;
//    private String name;
//    private String department;
//    private double salary;
//
//    // Constructor to initialize employee details
//    public Employee1(int id, String name, String department, double salary) {
//        this.id = id;
//        this.name = name;
//        this.department = department;
//        this.salary = salary;
//    }
//
//    // Returns employee name
//    public String getName() {
//        return name;
//    }
//
//    // Returns employee salary
//    public double getSalary() {
//        return salary;
//    }
//
//    // Displays employee details
//    public void display() {
//        System.out.println(
//                "ID: " + id +
//                        ", Name: " + name +
//                        ", Department: " + department +
//                        ", Salary: " + salary
//        );
//    }
//
//    // Converts employee details into a string
//    @Override
//    public String toString() {
//        return String.format(
//                "Employee{id=%d, name='%s', dept='%s', salary=%.2f}",
//                id, name, department, salary
//        );
//    }
//}
//
//// Main class
//public class StreamDemo {
//
//    public static void main(String[] args) {
//
//        // Display student name
//        System.out.println("Puskar Gurung");
//
//        // Creating a list of employees
//        List<Employee> employees = Arrays.asList(
//                new Employee(1, "Puskar", "IT", 65000),
//                new Employee(2, "Sujan", "HR", 45000),
//                new Employee(3, "Isha", "IT", 72000),
//                new Employee(4, "Abhay", "Finance", 58000)
//        );
//
//        // Filtering employees whose salary is greater than 50,000,
//        // sorting them by name, and collecting them into a new list
//        List<Employee> result = employees.stream()
//                .filter(emp1 -> emp1.getSalary() > 50000)
//                .sorted(Comparator.comparing(emp -> emp.getName()))
//                .collect(Collectors.toList());
//
//        // Displaying the filtered and sorted employees
//        result.forEach(emp -> emp.display());
//    }
//}