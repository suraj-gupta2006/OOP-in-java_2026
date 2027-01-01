//import java.util.*;
//import java.util.stream.Collectors;
//
//    class EmployeeDemo {
//
//        private int id;
//        private String name;
//        private String department;
//        private double salary;
//
//        public Employee(int id, String name, String department, double salary) {
//            this.id = id;
//            this.name = name;
//            this.department = department;
//            this.salary = salary;
//        }
//
//        public String getName() {
//            return name;
//        }
//
//        public double getSalary() {
//            return salary;
//        }
//
//        @Override
//        public String toString() {
//            return String.format(
//                    "Employee(id=%d, name='%s', dept='%s', salary=%.2f)",
//                    id, name, department, salary
//            );
//        }
//    }
//
//    public class StreamDemo {
//
//        public static void main(String[] args) {
//
//            List<Employee> employees = Arrays.asList(
//                    new Employee(1, "Sharat", "IT", 65000),
//                    new Employee(2, "Sujan", "HR", 45000),
//                    new Employee(3, "Isha", "IT", 72000),
//                    new Employee(4, "Abhay", "Finance", 58000)
//            );
//
//            List<Employee> result = employees.stream()
//                    .filter(emp -> emp.getSalary() > 50000)
//                    .sorted(Comparator.comparing(Employee::getName))
//                    .collect(Collectors.toList());
//
//            result.forEach(System.out::println);
//        }
//    }
//}
