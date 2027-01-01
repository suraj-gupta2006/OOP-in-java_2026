package Unit5;

public class Exception2 {
    static void main() {
        try{
            String msg = null;
            System.out.println(msg.length());
        }catch(NullPointerException e1){
            System.out.println("Suraj Gupta");
            System.out.println("Null pointer exception occurred !!!");
        }
        try{
            int num = Integer.parseInt("4.5");
            System.out.println(num);
        }catch (NumberFormatException e2){
            System.out.println("Number format missed match");
        }
    }
}
// print