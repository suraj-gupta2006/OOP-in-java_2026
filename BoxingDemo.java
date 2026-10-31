import java.util.ArrayList;

public class BoxingDemo {
    public static void main(String[] args) {

        // Creating ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // Autoboxing
        list.add(10);
        list.add(20);
        list.add(30);

        // Unboxing
        int sum = 0;

        for (Integer num : list) {
            sum += num;
        }
System.out.println("suraj gupta");
        System.out.println("Sum = " + sum);
    }
}