package JavaBasics.Practical.ExceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class checkedException {
    public static void main(String[] args) {
        //FileReader reader = new FileReader("data.txt");            // This code produces a compilation error because FileReader can throw FileNotFoundException, which is a checked exception.

        try {
            FileReader reader = new FileReader("data.txt");
        }
        catch (IOException e) {
            System.out.println("File not found");
        }
    }
}
