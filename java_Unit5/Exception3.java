package Unit5;
// WAP that accesses an array elements outside its bounds.
//use exception handling to display a friendly error message
public class Exception3 {
    static void main() {
        int[] a={10,5,8};
        try{
            System.out.println("Suraj Gupta");
            System.out.println(a[1]);

        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("You tried to access an invalid index !!!");
        }
        System.out.println("Program finishing....");
    }
}
