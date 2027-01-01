package Unit6;

import java.io.*;

//Unit 6 File Handling in Java
//1. copy file using Byte Stream
public class ByteCopy {
    static void main() {
        System.out.println("Suraj Gupta");
        String source = "D:\\OOP IN JAVA\\Moon\\src\\Unit6\\source.txt";
        String destination = "destination.txt";
        try(FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(destination)){
            int b;
            while((b = fis.read()) != -1){
                fos.write(b);
            }
            System.out.println("File copied successfully.");
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
