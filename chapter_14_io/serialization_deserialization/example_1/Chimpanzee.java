package serialization_deserialization.example_1;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import serialization_deserialization.read_write_file.WriteReadObject;

public class Chimpanzee implements Serializable {
    private static final long serialVersionUID = 2L;
    private transient String name;
    private transient int age;
    private static char type = 'C';
    { this.age = 14; }

    public Chimpanzee() {
        this.name = "Unknown";
        this.age = 12;
        this.type = 'Q';
    }

    public Chimpanzee(String name, int age, char type) {
        this.name = name;
        this.age = age;
        this.type = type;
    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return this.age;
    }

    public char getType() {
        return this.type;
    }

     public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setType(char type) {
        this.type = type;
    }

    public String toString() {
        String result = String.format(
            "[name=%s, age=%d, type=%s]", this.name, this.age, this.type);
        return result;
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        var chimpanzees = new ArrayList<Chimpanzee>();
        chimpanzees.add(new Chimpanzee("Ham", 2, 'A'));
        chimpanzees.add(new Chimpanzee("Enos", 4, 'B'));

        File dataFile = new File("./serialization_deserialization/example_1/chimpanzee.data");
        WriteReadObject<Chimpanzee> writeReadObject = new WriteReadObject<>();
        writeReadObject.saveToFile(chimpanzees, dataFile);
        
        var chimpanzeesFromDisk = writeReadObject.readFromFile(dataFile);
        System.out.println(chimpanzeesFromDisk);
        
    }





    
}
