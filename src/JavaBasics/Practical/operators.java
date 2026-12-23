package JavaBasics.Practical;
import java.util.*;

public class operators {

    public static void arithmeticOperators() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter the second number: ");
        double num2 = sc.nextDouble();

        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double quotient = num1 / num2;
        double remainder = num1 % num2;

        System.out.println("The sum of the two numbers is: " + sum);
        System.out.println("The difference of the two numbers is: " + difference);
        System.out.println("The product of the two numbers is: " + product);
        System.out.println("The quotient of the two numbers is: " + quotient);
        System.out.println("The remainder of the two numbers is: " + remainder);
    }

    public static void unaryOperators() {
        System.out.println("- unary operator and + unary operator");
        // Declaring a custom variable
        int n1 = 20;
        int n2 = 22;
        // Printing the above variable
        System.out.println("Number = " + n1);
        System.out.println("Number = " + n2);
        // Performing unary operation
        n1 = -n1;
        n2 = +n2;
        // Printing the above result number
        // after unary operation
        System.out.println("Unary - = " + n1);
        System.out.println("Unary + = " + n2);

        // Initializing variables
        boolean cond = true;
        int a = 10, b = 1;
        System.out.println("! unary operator");
        // Displaying values stored in above variables
        System.out.println("Cond is: " + cond);
        System.out.println("Var1 = " + a);
        System.out.println("Var2 = " + b);

        // Displaying values stored in above variables
        // after applying unary NOT operator
        System.out.println("Now cond is: " + !cond);
        System.out.println("!(a < b) = " + !(a < b));
        System.out.println("!(a > b) = " + !(a > b));

        System.out.println("increment and decrement operator");
        int x = 10, y = 10;

        // Increment and decrement
        System.out.println("Post-increment: " + (x++)); // 10
        System.out.println("Pre-increment: " + (++x));  // 12
        System.out.println("Post-decrement: " + (y--)); // 10
        System.out.println("Pre-decrement: " + (--y));  // 8

    }

    public static void assignmentOperators() {
        System.out.println("Simple Assignment operators");
        // Declaring variables
        int num;
        String name;

        // Assigning values
        num = 10;
        name = "GeeksforGeeks";

        // Displaying the assigned values
        System.out.println("num is assigned: " + num);
        System.out.println("name is assigned: " + name);

        // Declaring variables
        int num1 = 10, num2 = 20;
        // Adding & Assigning values
        num1 += num2;
        System.out.println("Add and Assign");
        // Displaying the assigned values
        System.out.println("num1 = " + num1);
        System.out.println("Subtract and Assign");
        num1 = 10;
        // Subtracting & Assigning values
        num1 -= num2;
        // Displaying the assigned values
        System.out.println("num1 = " + num1);

        num1 = 10;

    }

    public static void main(String args []) {
        //arithmeticOperators();
        //unaryOperators();
        assignmentOperators();
    }
}
