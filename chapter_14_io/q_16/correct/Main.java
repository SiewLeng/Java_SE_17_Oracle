package q_16.correct;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    private void echo() throws IOException {
        var o = new FileWriter("./q_16/new-zoo.txt");
        try(var f = new FileReader("./q_16/zoo-data.txt");
        var b = new BufferedReader(f); o) {
            String line;
            while((line = b.readLine()) != null) {
                o.write(line);
                o.write("\n");
            }
            o.write("");
        }
    }

    public static void main(String[] args) throws IOException {
        new Main().echo();
    }
    
}
