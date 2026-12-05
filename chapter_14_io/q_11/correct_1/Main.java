package q_11.correct_1;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class Main {

    public static void run() throws FileNotFoundException, IOException {
        var is = new BufferedInputStream(new FileInputStream("./q_11/z.txt"));
        InputStream wrapper = new BufferedInputStream(is);
        try(wrapper) {
            byte[] allBtyes = wrapper.readAllBytes();
            for (byte item: allBtyes)
                System.out.print(item + " ");
        }
    }

    public static void main(String[] args) throws FileNotFoundException, IOException {
        run();
    }

    
}
