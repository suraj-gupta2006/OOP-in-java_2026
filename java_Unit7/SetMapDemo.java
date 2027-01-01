package Unit7;

import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeSet;

public class SetMapDemo {
    public static void main(String[] args) {
        System.out.println("Suraj Gupta");
        HashSet<String> emails = new HashSet<>();
        emails.add("suraj@example.com");
        emails.add("sujan@example.com");
        emails.add("suraj@example.com"); // duplicate ignored
        System.out.println("Unique emails: " + emails);

        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        System.out.println("Sorted numbers: " + numbers);

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "kamal");
        map.put(2, "Samir");
        System.out.println("Map: " + map);
    }
}