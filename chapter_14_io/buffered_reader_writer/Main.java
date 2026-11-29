package buffered_reader_writer;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class Main {
    public final static String SOURCE_FILE = "./buffered_reader_writer/source.txt";
    public final static String TARGET_FILE = "./buffered_reader_writer/target.txt";
    
    public static void run() {
        try(BufferedReader br = new BufferedReader(new FileReader(new File(SOURCE_FILE)));
        BufferedWriter bw = new BufferedWriter(new FileWriter(new File(TARGET_FILE)))) {
            String lineRead;
            while((lineRead = br.readLine()) != null) {
                System.out.println("line read: " + lineRead);
                bw.write(lineRead);
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        run();
    }
}
