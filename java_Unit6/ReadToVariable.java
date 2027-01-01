package Unit6;

import java.io.*;
import java.nio.file.*;

public class ReadToVariable {

    public static void main(String[] args) throws IOException {
        System.out.println("Suraj Gupta");
        String content = Files.readString(Path.of("D:\\OOP IN JAVA\\Moon\\src\\data.txt"));
        System.out.println("Content read:");
        System.out.println(content);
        Files.writeString(Path.of("copy.txt"), content);
    }
}