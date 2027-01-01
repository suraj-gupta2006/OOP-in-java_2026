package Unit6;

import java.io.*;

//copy text file using character stream
public class CharCopy {
    static void main() {
        System.out.println("Suraj Gupta");
        String source = "D:\\OOP IN JAVA\\Moon\\src\\Unit6\\source.txt";
        String destination = "destination.txt";
       try( BufferedReader br = new BufferedReader(new FileReader(source));
        BufferedWriter bw = new BufferedWriter(new FileWriter(destination))) {
        String msg;
           while(( msg = br.readLine()) != null){
               bw.write(msg);
               bw.newLine();
           }
           System.out.println("Text File Copied.");
        }catch (IOException e){
           System.out.println(e.getMessage());
       }
    }
}
