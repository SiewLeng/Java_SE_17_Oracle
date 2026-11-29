package file_reader_writer.example_1;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void printCharArray(char[] charArray) {
        String s = "";
        for (char c:charArray) {
            s  = s + c;
        }
        System.out.println(s);
    }

     public static void runCorrect(int offset, int len, int bufferLength) {
        try(FileReader fr = new FileReader(new File("./file_reader_writer/example_1/source.txt"));
            FileWriter fw = new FileWriter(new File("./file_reader_writer/example_1/target.txt"));) {
            char[] buf = new char[bufferLength];
            for (int i = 0; i < buf.length; i++) {
                buf[i] = '*';
            }
            int lengthRead;
            while ((lengthRead = fr.read(buf, offset, len)) > 0) {
                // len - Maximum number Of characters to read
                // lengthRead - number of characters read which is <= len
                // store the char into buf starting from offset index to (lengthRead - offset - 1) index
                System.out.println("lengthRead: " + lengthRead);
                printCharArray(buf);
                fw.write(buf, 0, lengthRead);
            }
        } catch (IOException e) {
        }
    }

    public static void runIncorrect(int offset, int len, int bufferLength) {
        try(FileReader fr = new FileReader(new File("./file_reader_writer/example_1/source.txt"));
            FileWriter fw = new FileWriter(new File("./file_reader_writer/example_1/target.txt"));) {
            char[] buf = new char[bufferLength];
            for (int i = 0; i < buf.length; i++) {
                buf[i] = '*';
            }
            int lengthRead;
            while ((lengthRead = fr.read(buf, offset, len)) > 0) {
                // len - Maximum number Of characters to read
                // lengthRead - number of characters read which is <= len
                // store the char into buf starting from offset index to (lengthRead - offset - 1) index
                System.out.println("lengthRead: " + lengthRead);
                printCharArray(buf);
                fw.write(buf, 0, bufferLength);
            }
        } catch (IOException e) {
        }
    }

    public static void main(String[] args) {
        // runIncorrect(1, 14, 16);
        runCorrect(0, 16, 16);
    }
    
}
