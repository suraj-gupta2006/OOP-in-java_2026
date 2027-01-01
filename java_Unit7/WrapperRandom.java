package Unit7;
//use valueOf() and parseXxx() methods of wrapper classes. WAP that
//generates a random integer, double and byte using wrapper methods.

public class WrapperRandom {
    static void main() {
        System.out.println("Suraj Gupta");
        int num = Integer.parseInt("15");
        Integer x = Integer.valueOf("27");
        System.out.println("Parsed value = "+num);
        System.out.println("Wrapped value = "+x);

        int randomNumber =  (int) (Math.random()*100);//40.8=>40
        System.out.println("Random number = "+randomNumber);
    }
}
