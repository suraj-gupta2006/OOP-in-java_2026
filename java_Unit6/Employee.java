package Unit6;

import java.io.*;
//serialize and deserialize
public class Employee implements Serializable {
    String name;
    int age;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
//    @Override
//    public String toString(){
//        System.out.println("Name = "+name+" Age = "+age);
//        return "";
class SerializableDemo{
    static void main() throws Exception{
        System.out.println("Suraj Gupta");
        //serialization - write to file
        Employee e = new Employee("Suraj",19);
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("employee.dat"));
        oos.writeObject(e);
        oos.close();

        //deserialization - input from file
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("employee.dat"));
        Employee e1 = (Employee) ois.readObject();
        System.out.println("Name = "+e1.name+" Age = "+e1.age);
    }
}
