package Unit7;
//Create two programs: one that uses ArrayList and another
//that uses LinkedList to store a list of employees. Show
//add, remove, search operations.

import java.util.*;

public class ListDemo {
    static void main() {
        System.out.println("Suraj Gupta");
        ArrayList<String> list = new ArrayList<>();
        list.add("Ram");
        list.add("Shyam");
        list.add("Hari");
        list.remove("Shyam");
        System.out.println("ArrayList = "+list);
        System.out.println("List contains = "+list.contains("Sujan"));


         LinkedList<String> linkedList = new LinkedList<>();
         linkedList.add("Geeta");
         linkedList.add("SURAJ");
        System.out.println("LinkedList: "+linkedList);
    }
}
