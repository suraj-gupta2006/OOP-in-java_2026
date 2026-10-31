public class WrapperRandom {
    public static void main(String[] args) {

        // Using valueOf()

        Integer intObj = Integer.valueOf(15);
        Double dObj = Double.valueOf(3.14);

        System.out.println("Integer object: " + intObj);
        System.out.println("Double object: " + dObj);

        // Generating random numbers
        int randInt = (int)(Math.random() * 100);
        double randDouble = Math.random() * 1000;
        byte randByte = (byte)(Math.random() * 127);

        System.out.println("Random int: " + randInt);
        System.out.println("Random double: " + randDouble);
        System.out.println("Random byte: " + randByte);
        System.out.println("suraj gupta");
    }
}