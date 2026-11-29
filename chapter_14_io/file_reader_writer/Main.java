package file_reader_writer;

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

    public static void run() {
        try(FileReader fr = new FileReader(new File("./file_reader_writer/source.txt"));
            FileWriter fw = new FileWriter(new File("./file_reader_writer/target.txt"));) {
            char[] buf = new char[16];
            for (int i = 0; i < buf.length; i++) {
                buf[i] = '*';
            }
            int len = 14;
            int offset = 1;
            int lengthRead;
            while ((lengthRead = fr.read(buf, offset, len)) > 0) {
                // len - Maximum number Of characters to read
                // lengthRead - number of characters read which is <= len
                // store the char into buf starting from offset index to (lengthRead - offset - 1) index
                System.out.println("lengthRead: " + lengthRead);
                printCharArray(buf);
                fw.write(buf, 0, buf.length);
            }
        } catch (IOException e) {
        }
    }

    public static void main(String[] args) {
        run();
    }
    
}
