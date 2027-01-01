package Unit7;
//Create student list, use Iterator to traverse, write Comparator
//to sort by name-Collections.sort(list,lambda expression).

import java.util.*;

class Student{//List<Student>
    String name;
    int roll;
    public Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }
    @Override
    public String toString(){
        return name+" Roll: "+roll;
    }
}

public class IteratorComparator {
    static void main() {
        System.out.println("Suraj gupta");
        //creating list and adding records
        List<Student> students = new ArrayList<>();
        students.add(new Student("SURAJ GUPTA",12));//s1
        students.add(new Student("Rachit Nakarmi",2));//s2
        students.add(new Student("Adhiraj Gurung",8));//s3

        //traversing records and displaying
        Iterator<Student> it = students.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        //displaying records sorting by name
        Collections.sort(students,(a,b) ->
            a.name.compareTo(b.name)//ascending order
           // b.name.compareTo(a.name)//descending order
        );

        //display the list
        System.out.println("Sorted alphabetically");
        for(Student student:students){
            System.out.println(student);
        }
    }
}
