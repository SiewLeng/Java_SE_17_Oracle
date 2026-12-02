package q_9;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;

public class Test {

    public void copyFile(File file1, File file2) throws Exception {
        var reader = new InputStreamReader(new FileInputStream(file1));
        try (var writer = new FileWriter(file2)){
            char[] buffer = new char[10];
            while(reader.read(buffer) != -1) {
                System.out.println("buf: " + new String(buffer));
                writer.write(buffer);
            }
        } 
    }

    public static void main(String[] args) throws Exception {
        Test t = new Test();
        t.copyFile(new File("./q_9/text.txt"), new File("./q_9/textCopy.txt"));
        // t.copyFile(new File("./q_9/apple.png"), new File("./q_9/appleCopy.png"));
    }
}
