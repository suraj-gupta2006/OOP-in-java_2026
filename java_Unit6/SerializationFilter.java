package Unit6;

import java.io.*;

class Student implements Serializable {
    String name, address;
    int roll;

    Student(String name, String address, int roll) {
        this.name = name;
        this.address = address;
        this.roll = roll;
    }

    @Override
    public String toString() {
        return name + " from " + address + " (" + roll + ")";
    }
}

public class SerializationFilter {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        System.out.println("Suraj Gupta");
        Student[] students = {
                new Student("RAM", "Kathmandu", 1),
                new Student("SAMIR", "Pokhara", 2),
                new Student("PUSKAR", "Kathmandu", 3),
                new Student("SURAJ", "Biratnagar", 4)
        };

        // Serialize
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("students.dat"));
        oos.writeObject(students);
        oos.close();

        // Deserialize
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("students.dat"));
        Student[] restored = (Student[]) ois.readObject();
        ois.close();

        System.out.println("Students from Kathmandu:");
        for (Student s : restored) {
            if (s.address.equalsIgnoreCase("Kathmandu")) {
                System.out.println(s);
            }
        }
    }
}