package JavaBasics.Practical.ExceptionHandling;


import java.io.FileReader;
import java.io.IOException;

public class throwAndthrows {

    // throwing an exception from a method
    static void checkAge(int age){                             // The checkAge() method explicitly throws an IllegalArgumentException when the age is below 18. The matching catch block handles the exception and prints its message.
        if (age < 18) {
            throw new IllegalArgumentException(
                    "Age must be 18 or above"
            );
        }
    }

    // throwing multiple exceptions
    static void validate(int age, double balance) {

        if (age < 18) {
            throw new IllegalArgumentException("Invalid age");
        }

        if (balance < 1000) {
            throw new IllegalArgumentException("Minimum balance required");
        }

        System.out.println("Validation successful");
    }

    public static void throwingCheckedException() {

        // throw new Exception("Something went wrong");  // this will give error because it must be declare using throws or it should handle using try-catch

        try {
            throw new Exception("Something went wrong");
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Demonstrating the throws Keyword
    static void readFile() throws IOException {
        FileReader reader = new FileReader("data.txt");
    }


    public static void main(String[] args){
        try{
            checkAge(15);
        } catch (IllegalArgumentException e){
            System.out.println("Exception caught: " + e.getMessage());
        }

        try {
            validate(15,100);
        }
        catch (IllegalArgumentException e) {}

        throwingCheckedException();

        // 1. main() calls readFile().
        //2. readFile() attempts to open the file.
        //3. The file is missing, so an exception occurs.
        //4. readFile() does not handle the exception.
        //5. The exception propagates to main().
        //6. The catch block in main() handles it.

        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("Unable to read the file");
        }
    }
}
