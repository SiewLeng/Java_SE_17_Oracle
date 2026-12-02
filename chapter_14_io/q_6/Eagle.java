package q_6;

import java.io.File;
import java.io.IOException;
import serialization_deserialization.read_write_file.WriteReadObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

class Bird {
    protected transient String name;
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    public Bird() {
        this.name = "Matt";
    }
}

public class Eagle extends Bird implements Serializable {
    { this.name = "Olivae"; }

    public Eagle() {
        this.name = "Bridget";
    }

    public String toString() {
        return String.format("[name=%s]", getName());
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        var e = new Eagle();
        e.name = "Adeline";
        List<Eagle> eagles = new ArrayList<>(List.of(e));
        File dataFile = new File("./q_6/eagles.data");
        WriteReadObject<Eagle> writeReadObject = new WriteReadObject<Eagle>();
        writeReadObject.saveToFile(eagles, dataFile);
        List<Eagle> eaglesFromFile = writeReadObject.readFromFile(dataFile);
        System.out.println(eaglesFromFile);

    }
}
