package serialization_deserialization.example_4;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import serialization_deserialization.read_write_file.WriteReadObject;

class Chimpanzee {
    private static final long serialVersionUID = 2L;
    private String name;
    private int age;
    private static char type = 'C';
    { this.age = 14; }

    public Chimpanzee() {
        System.out.println("Chimpanzee() is called to construct parent fields!");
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
    
    @Override 
    public String toString() {
        String result = String.format(
            "[name=%s, age=%d, type=%s]", this.name, this.age, this.type);
        return result;
    }

}

public class BabyChimpanzee extends Chimpanzee implements Serializable {
    private static final long serialVersionUID = 3L;
    private String mother = "Mom";
    public BabyChimpanzee() { super(); }

    public BabyChimpanzee(String name, char type) {
        super(name, 0, type);
    }

    public String getMother() {
        return this.mother;
    }

    public void setMother(String mother) {
        this.mother = mother;
    }
    
    @Override 
    public String toString() {
        String result = String.format(
            "[name=%s, age=%d, type=%s, mother=%s]", getName(), getAge(), getType(), this.mother);
        return result;
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        var babyChimpanzees = new ArrayList<BabyChimpanzee>();
        babyChimpanzees.add(new BabyChimpanzee("Ham Baby", 'A'));
        babyChimpanzees.add(new BabyChimpanzee("Enos Baby", 'C'));

        File dataFile = new File("./serialization_deserialization/example_4/babyChimpanzees.data");
        WriteReadObject<BabyChimpanzee> writeReadObject = new WriteReadObject<>();
        writeReadObject.saveToFile(babyChimpanzees, dataFile);
        
        System.out.println("read data from file: ");
        var babyChimpanzeesFromDisk = writeReadObject.readFromFile(dataFile);
        System.out.println(babyChimpanzeesFromDisk);
    }
}
