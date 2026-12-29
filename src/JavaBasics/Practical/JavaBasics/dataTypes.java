package JavaBasics.Practical.JavaBasics;

public class dataTypes {

    public static void data() {
        // Integer types
        byte age = 25;
        short students = 1000;
        int population = 2000000;
        long worldPopulation = 7800000000L;

        // Floating-point types
        float gravity = 9.81f;
        double pi = 3.141592653589793;

        // Character type
        char grade = 'A';

        // Boolean type
        boolean isPassed = true;

        System.out.println("Age: " + age);
        System.out.println("Students: " + students);
        System.out.println("Population: " + population);
        System.out.println("World Population: " + worldPopulation);
        System.out.println("Gravity: " + gravity);
        System.out.println("Value of Pi: " + pi);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + isPassed);

        System.out.println("Byte range: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("Short range: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("Integer range: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("Long range: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        System.out.println("Float range: " + Float.MIN_VALUE + " to " + Float.MAX_VALUE);
        System.out.println("Double range: " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);
    }

    public static void promotions() {
        System.out.println("Type Promotions : ");
        // Declaring byte array
        byte z = 50;
        // Type casting int to byte
        z = (byte)(z * 2);
        System.out.println("Explicit type of Expression");
        // Display value in byte
        System.out.println("z : " + z);

        // Declaring and initializing primitive types
        byte b = 42;
        char c = 'a';
        short s = 1024;
        int i = 50000;
        float f = 5.67f;
        double d = .1234;
        // The Expression
        double result = (f * b) + (i / c) - (d * s);
        System.out.println("Automatic type of Expression");
        // Printing the result obtained after
        // all the promotions are done
        System.out.println("result = " + result);
    }

    public static void wrapperclasses() {
        System.out.println("Auto-boxing");
        int num1 = 100;
        Integer number1 = num1;
        System.out.println(num1);
        System.out.println("Unboxing");
        Integer number2 = 100;
        int num2 = number2;
        System.out.println(num2);
    }

    public static void typeConversion () {
        //widening
        // Define int variables
        int num1 = 5004;
        double num2 = 2.5;
        double sum = num1 + num2;
        System.out.println("widening");
        // show output
        System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum);

        //Narrowing
        // Define int variable
        int num = 5004;
        // Type casting int to double
        double doubleNum = (double) num;
        System.out.println("Narrowing");
        // show output
        System.out.println("The value of " + num + " after converting to the double is " + doubleNum);
        // Type casting double to int
        int convertedInt = (int) doubleNum;
        // show output
        System.out.println("The value of " + doubleNum + " after converting to the int again is " + convertedInt);
    }

    public static void main(String[] args){
        data();
        typeConversion();
        promotions();
        wrapperclasses();
    }
}
