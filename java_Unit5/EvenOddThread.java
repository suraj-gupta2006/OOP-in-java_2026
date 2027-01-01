package Unit5;
// WAP to create two threads where one thread prints even numbers
// and second thread prints odd numbers from 100-200
public class EvenOddThread {
    static void main() {
        Thread evenThread = new Thread(()->{
            for(int i=100;i<=200;i+=2){
                System.out.println("Even Thread = "+i);
            }
        });
        Thread oddThread = new Thread(()->{
            for(int i=101;i<=199;i+=2){
                System.out.println("Odd Thread = "+i);
            }
        });
        evenThread.start();
        oddThread.start();
    }
}