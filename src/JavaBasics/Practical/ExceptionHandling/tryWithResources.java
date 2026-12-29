package JavaBasics.Practical.ExceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class tryWithResources {
    public static void main(String[] args) {
        //We haven't written reader.close() anywhere
        //Java automatically closes the FileReader when the try block finishes, whether it finishes normally or because an
        // exception occurs.
        try (FileReader reader = new FileReader("data.txt")) {

            int data = reader.read();

            System.out.println((char) data);

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }
    }
}
