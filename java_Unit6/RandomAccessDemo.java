package Unit6;

import java.io.*;

public class RandomAccessDemo {

    static final int ID_SIZE = 4;
    static final int NAME_SIZE = 10; // will use writeUTF (dynamic length) for simplicity
    static final int MARKS_SIZE = 8;

    public static void main(String[] args) throws IOException {
        System.out.println("Suraj Gupta");
        RandomAccessFile raf = new RandomAccessFile("records.dat", "rw");

        // Write two records
        raf.writeInt(1);
        raf.writeUTF("Suraj".substring(0, Math.min(8, "Suraj".length()))); // fit
        raf.writeDouble(88.5);
        raf.writeInt(2);
        raf.writeUTF("Rulz");
        raf.writeDouble(92.0);

        // Move back to first record and read
        raf.seek(0);
        int id = raf.readInt();
        String name = raf.readUTF();
        double marks = raf.readDouble();
        System.out.println("First record: " + id + " " + name + " " + marks);

        // Move to second record (we don't know exact offset, so we can manually skip)
        // For demonstration, we can close and reopen, or use pointer arithmetic
        // Here we just read sequentially:
        id = raf.readInt();
        name = raf.readUTF();
        marks = raf.readDouble();
        System.out.println("Second record: " + id + " " + name + " " + marks);

        raf.close();
    }
}