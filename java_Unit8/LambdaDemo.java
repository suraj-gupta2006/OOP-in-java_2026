package Unit8;
/*
Lab 4: Lambda Expressions
Question
Write a Java program that demonstrates lambda expressions by implementing
the Runnable interface and a custom functional interface Calculator with a
method int operate(int a, int b). Use lambdas to print a message from a
thread and to perform addition and multiplication.
 */
@FunctionalInterface
interface Calculator {
    int operate(int a, int b);
}

public class LambdaDemo {
    public static void main(String[] args) {
        System.out.println("Suraj Gupta");
        // Runnable lambda
        Runnable task = () -> System.out.println("Running in a lambda thread");
        Thread thread = new Thread(task);
        thread.start();

        // Calculator lambdas
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println("10 + 5 = " + add.operate(10, 5));
        System.out.println("10 * 5 = " + multiply.operate(10, 5));
    }
}
