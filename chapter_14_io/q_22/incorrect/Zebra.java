package q_22.incorrect;

import serialization_deserialization.read_write_file.WriteReadObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.IOException;

public class Zebra implements Serializable {
    private transient String name = "George";
    private static String birthPlace = "Africa";
    private transient Integer age;
    List<Zebra> friends = new ArrayList<>();
    private Object strips = new Object();
    { age = 10; }

    public Zebra() {
        this.name = "Sophia";
    }

    public String toString() {
        return String.format(
            "[name=%s,birthPlace=%s,age=%d,friends=%s,strips=%s]", 
            this.name, Zebra.birthPlace, this.age, this.friends, this.strips);
    }

    static Zebra writeAndRead(Zebra z) throws IOException, ClassNotFoundException  {
        File dataFile = new File("./q_22/zebra.data");
        List<Zebra> zebras = List.of(z);
        WriteReadObject<Zebra> writeReadObject = new WriteReadObject<>();
        writeReadObject.saveToFile(zebras, dataFile);
        List<Zebra> zebraReadFromFile = writeReadObject.readFromFile(dataFile);
        if (!zebraReadFromFile.isEmpty()) return zebraReadFromFile.get(0);
        return null;
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        var zebra = new Zebra();
        zebra = writeAndRead(zebra);
    }

    
}
