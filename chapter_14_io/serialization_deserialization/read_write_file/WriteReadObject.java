package serialization_deserialization.read_write_file;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class WriteReadObject<T> {

    public void saveToFile(List<T> items, File dataFile) throws IOException {
        try (var out = new ObjectOutputStream(
            new BufferedOutputStream(
                new FileOutputStream(dataFile)
            )
        )) {
            for (T item:items) {
                out.writeObject(item);
            }
        }  
    }

    public List<T> readFromFile(File dataFile) throws IOException, ClassNotFoundException {
        var items = new ArrayList<T>();
        try (var in = new ObjectInputStream(
            new BufferedInputStream(
                new FileInputStream(dataFile)
            )
        )) {
            while (true) {
                var object = in.readObject();
                 items.add((T) object);
                
            }
        }  catch (EOFException e) {
            System.out.println("End of File Reached Exception");
        }
        return items;
    }
    
    
}
