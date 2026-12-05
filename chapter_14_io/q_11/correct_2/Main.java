package q_11.correct_2;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;

public class Main {

    public static void run() throws FileNotFoundException, IOException {
        var is = new BufferedInputStream(new FileInputStream("./serialization_deserialization/example_2/chimpanzee.data"));
        InputStream wrapper = new ObjectInputStream(is);
        try(wrapper) {
            byte[] allBtyes = wrapper.readAllBytes();
            System.out.println("length: " + allBtyes.length);
            for (byte item: allBtyes)
                System.out.print(item + " ");
        }
    }

    public static void main(String[] args) throws FileNotFoundException, IOException {
        run();
    }

}
