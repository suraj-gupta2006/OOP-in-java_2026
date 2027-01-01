package Unit4;

class Printer {
    void print(int a) {
             System.out.println("Integer: " + a);
    }
    void print(double a) {
        System.out.println("Double: " + a);
    }
    void print(String s) {
        System.out.println("String: " + s);
    }
}

public class OverloadingDemo {
    public static void main(String[] args) {
        Printer p = new Printer();
        System.out.println("Puskar Gurung");
        p.print(150);
        p.print(5.99);
        p.print("Hello Puskar Welcome to BCA");
    }
}
