package Unit5;
//WAP that starts three threads, each performing a different task
//(e.g. counting,displaying a message, computing factorial), running
//concurrently.
//lamba expression-equivalent to implementing Runnable interface
//Thread t = new Thread(()->{
//});
public class ConcurrentTask {
    static void main() {
        System.out.println("Suraj Gupta");
        Thread t1 = new Thread(()->{
            for(int i=1;i<=5;i++){
                System.out.println("Counting = "+i);
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());;
                }
            }
        });
        Thread t2 = new Thread(()->{
            System.out.println("Hello from Thread 2.");
        });
        Thread t3 = new Thread(()->{
                int fact = 1;
                for(int i=1;i<=5;i++){
                    fact = fact * i;
                }
            System.out.println("Factorial = "+fact);
        });
        t1.start();
        t2.start();
        t3.start();
    }
}