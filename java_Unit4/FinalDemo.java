package Unit4;

final class FinalClass {
    final double PI = 3.1415;
    final void show() { System.out.println("Final method"); }
}

// Attempting to extend FinalClass would cause error
public class FinalDemo {
    public static void main(String[] args) {
        System.out.println("Puskar Gurung");
        FinalClass fc = new FinalClass();
        System.out.println("PI = " + fc.PI);
        fc.show();
    }
}
