package nov07;

import java.io.File;
import java.io.IOException;

public class ForLoopExample2 {
    public static void main(String[] args) {

        try {
            File f = new File("student.txt");
            if (f.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("File already exists");
            }

        } catch (IOException e) {
            System.out.println("An error occurred");
        }
    }
}