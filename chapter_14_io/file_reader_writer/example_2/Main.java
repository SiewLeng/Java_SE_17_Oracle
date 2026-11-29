package file_reader_writer.example_2;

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

    public static void runCorrect(int bufferLength) {
        try(FileReader fr = new FileReader(new File("./file_reader_writer/example_2/source.txt"));
            FileWriter fw = new FileWriter(new File("./file_reader_writer/example_2/target.txt"));) {
            char[] buf = new char[bufferLength];
            for (int i = 0; i < buf.length; i++) {
                buf[i] = '*';
            }
            int lengthRead;
            while ((lengthRead = fr.read(buf)) > 0) {
                // lengthRead - number of characters read which is <= bufferLength
                // store the char into buf starting from 0 index to (lengthRead - 1) index
                System.out.println("lengthRead: " + lengthRead);
                printCharArray(buf);
                fw.write(buf, 0, lengthRead);
            }
        } catch (IOException e) {
        }
    }

    public static void runInCorrect(int bufferLength) {
        try(FileReader fr = new FileReader(new File("./file_reader_writer/example_2/source.txt"));
            FileWriter fw = new FileWriter(new File("./file_reader_writer/example_2/target.txt"));) {
            char[] buf = new char[bufferLength];
            for (int i = 0; i < buf.length; i++) {
                buf[i] = '*';
            }
            int lengthRead;
            while ((lengthRead = fr.read(buf)) > 0) {
                // lengthRead - number of characters read which is <= bufferLength
                // store the char into buf starting from 0 index to (lengthRead - 1) index
                System.out.println("lengthRead: " + lengthRead);
                printCharArray(buf);
                fw.write(buf);
            }
        } catch (IOException e) {
        }
    }


    public static void main(String[] args) {
        // runCorrect(16);
        runInCorrect(16);
    }
    
}
