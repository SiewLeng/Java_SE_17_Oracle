package serialization_deserialization.example_3;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import serialization_deserialization.example_2.Chimpanzee;
import serialization_deserialization.read_write_file.WriteReadObject;

public class BabyChimpanzee extends Chimpanzee {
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

        File dataFile = new File("./serialization_deserialization/example_3/babyChimpanzees.data");
        WriteReadObject<BabyChimpanzee> writeReadObject = new WriteReadObject<>();
        writeReadObject.saveToFile(babyChimpanzees, dataFile);
        
        var babyChimpanzeesFromDisk = writeReadObject.readFromFile(dataFile);
        System.out.println(babyChimpanzeesFromDisk);
    }

}