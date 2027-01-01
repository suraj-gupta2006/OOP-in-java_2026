package Unit5;

import java.util.Scanner;

//Create a custom exception NameToolLongException.
//read a college name; if its length exceeds 50,
// throw the exception
public class NameTooLongException extends Exception {
    NameTooLongException(String msg){
        super(msg);
    }
}
class College{
    static void main() {
        System.out.println("Suraj Gupta");
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter college name:");
            String collegeName = sc.nextLine();
            if(collegeName.length()>50){
                throw new NameTooLongException("college name can't accepted. ");
            }
            System.out.println("Name accepted.");
        }catch(NameTooLongException e){
            System.out.println(e.getMessage());
        }finally{
            sc.close();
        }
    }
}
