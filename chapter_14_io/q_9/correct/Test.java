package q_9.correct;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Test {

    public void copyFile(File file1, File file2) throws Exception {
        try (var reader = new BufferedInputStream(new FileInputStream(file1));
             var writer = new BufferedOutputStream(new FileOutputStream(file2))) {
            int bufSize = 10;
            int offSet = 0;
            int len = bufSize;
            byte[] buffer = new byte[bufSize];
            int lengthRead;
            while ((lengthRead = reader.read(buffer, offSet, len)) != -1) {
                System.out.println("buf: " + new String(buffer, 0, lengthRead));
                writer.write(buffer, offSet, lengthRead);
            }
        }
    }

    public static void main(String[] args) throws Exception {
        Test t = new Test();
        // t.copyFile(new File("./q_9/text.txt"), new File("./q_9/textCopy.txt"));
        t.copyFile(new File("./q_9/apple.png"), new File("./q_9/appleCopy.png"));
    }
}
