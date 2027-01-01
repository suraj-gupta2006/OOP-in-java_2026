package Unit8;

import java.util.*;
import java.util.function.*;

public class MethodReferenceDemo {
    public static void main(String[] args) {
        System.out.println("Suraj Gupta");
        // 1. Static method reference (Math::sqrt)
        Function<Double, Double> sqrt = Math::sqrt;
        System.out.println("Sqrt(16) = " + sqrt.apply(16.0));

        // 2. Instance method reference on a particular object (System.out::println)
        Consumer<String> printer = System.out::println;
        printer.accept("Hello from method reference");

        // 3. Instance method reference on an arbitrary object of a particular type (String::length)
        Function<String, Integer> length = String::length;
        System.out.println("Length of 'Java' = " + length.apply("Java"));

        // 4. Constructor reference (ArrayList::new)
        Supplier<List<String>> listSupplier = ArrayList::new;
        List<String> list = listSupplier.get();
        list.add("Sharat");
        list.add("Sujan");
        System.out.println("List : " + list);
    }
}