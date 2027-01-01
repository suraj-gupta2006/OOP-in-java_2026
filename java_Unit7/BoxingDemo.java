package Unit7;

import java.util.ArrayList;

public class BoxingDemo {
    public static void main(String[] args) {
      System.out.println("Suraj Gupta");
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10); // autoboxing int -> Integer
        list.add(20);
        list.add(30);

        int sum = 0;
        for (Integer num : list) {
            sum += num; // unboxing
        }
        System.out.println("Sum = " + sum);
    }
}