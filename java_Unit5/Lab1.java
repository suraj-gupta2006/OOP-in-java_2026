package Unit5;
//WAP that divides two numbers input by the user. Handle
//ArithmeticException for division by zero and
//NumberFormatException for invalid input.

import java.util.Scanner;
public class Lab1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Suraj Gupta ");
            int a,b;
            System.out.println("Enter 1st number:");
            a = Integer.parseInt(sc.nextLine());
          //  System.out.println(a);
            System.out.println("Enter 2nd number:");
            b = Integer.parseInt(sc.nextLine());
            int c = a/b;
            System.out.println("Division = "+c);
        }catch(ArithmeticException e1){
            System.out.println("Denominator can't be zero!!!");
        }catch(NumberFormatException e2){
            System.out.println("Enter numbers only!!!");
        }finally {
            sc.close();
        }
    }
}
