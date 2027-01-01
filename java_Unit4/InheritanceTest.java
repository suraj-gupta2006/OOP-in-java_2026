package Unit4;

class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name; this.age = age;
    }
    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Employee extends Person {
    int empid;
    double salary;
    Employee(String name, int age, int empid, double salary) {
        super(name, age);
        this.empid = empid;
        this.salary = salary;
    }
    @Override
    void display() {
        super.display();
        System.out.println("EmpID: " + empid + ", Salary: " + salary);
    }
}

public class InheritanceTest {
    public static void main(String[] args) {
        System.out.println("Puskar Gurung");
        Employee e = new Employee("PUSKAR", 19, 108, 30000  );
        e.display();
    }
}
