package Unit5;
//Create two threads: one prints even numbers from 100 to 200,
//the other prints odd numbers from 100 to 200.
//Use wait() and notify() to ensure they print alternatively

public class EvenOddPrinter {
    int num =100;  //shared variable
    synchronized void evenPrint(){
        //lock
        while(num<=200){
            if(num%2 == 0){
                System.out.println("Even Thread: "+num);
                num++;
                notify();
            }else{
                try {
                    wait();
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());;
                }
            }
        }
    }
    synchronized void oddPrint(){
        while(num<=200){
            if(num%2 == 1){
                System.out.println("Odd Thread: "+num);
                num++;
                notify();
            }else{
                try {
                    wait();
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());;
                }
            }
        }
    }

    static void main() {
        System.out.println("Suraj Gupta");
        EvenOddPrinter eo = new EvenOddPrinter();
        Thread t1 = new Thread(()->{
            eo.evenPrint();
        });

        Thread t2 = new Thread(()->{
            eo.oddPrint();
        });

        t1.start();
        t2.start();
    }
}
