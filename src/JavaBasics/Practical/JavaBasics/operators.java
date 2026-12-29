package JavaBasics.Practical.JavaBasics;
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
        // Multiplying & Assigning values
        num1 *= num2;
        System.out.println("Multiply and Assign");
        // Displaying the assigned values
        System.out.println("num1 = " + num1);
        System.out.println("Divide and Assign");
        num1 = 60;
        // Dividing & Assigning values
        num1 /= num2;
        // Displaying the assigned values
        System.out.println("num1 = " + num1);

        num1 = 70;
        // Moduling & Assigning values
        num1 %= num2;

        // Displaying the assigned values
        System.out.println("num1 = " + num1);

        int a = 5;   // 0101
        a &= 3;      // 0011

        System.out.println("a : after bitwise & = " + a);

        a = 5;   // 0101
        // Performs bitwise OR operation and assigns the result. Sets bits where either operand has 1.
        a |= 3;      // 0011
        System.out.println("a : after bitwise | = " + a);

        a = 5;   // 0101
        // Performs bitwise XOR and assigns the result. Sets bit to 1 only when bits are different.
        a ^= 3;      // 0011
        System.out.println("a : after bitwise xor ^ = "+ a);

        a = 5;   // 0101
        a <<= 1;     // shift left by 1
        //Shifts bits to the left and assigns the result. Equivalent to multiplying by powers of 2.
        System.out.println("a : after bitwise left shift << = " + a);

        a = 8;   // 1000
        // Shifts bits to the right and assigns the result. Equivalent to dividing by powers of 2.
        a >>= 1;     // shift right by 1
        System.out.println("a : after bitwise left shift >> = " + a);
    }

    public static void relationalOperators() {
        // Initializing variables
        int var1 = 5, var2 = 10, var3 = 5;

        // Comparing var1 and var2 and
        // printing corresponding boolean value
        System.out.println(var1 + " == " + var2 + " " + (var1 == var2));

        // Comparing var1 and var3 and
        // printing corresponding boolean value
        System.out.println(var1 + " == " + var3 + " " + (var1 == var3));

        // Comparing var1 and var2 and
        // printing corresponding boolean value
        System.out.println(var1 + " != " + var2 + " " + (var1 != var2));

        // Comparing var1 and var3 and
        // printing corresponding boolean value
        System.out.println(var1 + " != " + var3 + " " + (var1 != var3));

        // Comparing var1 and var2 and
        // printing corresponding boolean value
        System.out.println(var1 + " > " + var2 + " " + (var1 > var2));

        // Comparing var1 and var3 and
        // printing corresponding boolean value
        System.out.println(var3 + " > " + var1 + " " + (var3 > var1));

        // Comparing var1 and var2 and
        // printing corresponding boolean value
        System.out.println(var1 + " < " + var2 + " " + (var1 < var2));

        // Comparing var2 and var3 and
        // printing corresponding boolean value
        System.out.println(var2 + " < " + var3 + " " + (var2 < var3));

        // Comparing var1 and var2 and
        // printing corresponding boolean value
        System.out.println(var1 + " >= " + var2 + " " + (var1 >= var2));

        // Comparing var2 and var3 and
        // printing corresponding boolean value
        System.out.println(var2 + " >= " +  var3 +  " " + (var2 >= var3));

        // Comparing var1 and var2 and
        // printing corresponding boolean value
        System.out.println(var1 + " <= " + var2 + " " + (var1 <= var2));

        // Comparing var2 and var3 and
        // printing corresponding boolean value
        System.out.println(var2 + " <= " + var3 + " " + (var2 <= var3));
    }

    public static void logicalOperators() {
        // initializing variables
        int a = 10, b = 20, c = 20, d = 0;

        // using logical AND to verify
        // two constraints
        if ((a < b) && (b == c)) {
            d = a + b + c;
            System.out.println("The sum is: " + d);
        }
        else
            System.out.println("False conditions");

        // initializing variables
        int w = 10, x = 1, y = 10, z = 30;
        // using logical OR to verify
        // two constraints
        if (w > x || y == z)
            System.out.println("One or both + the conditions are true");
        else
            System.out.println("Both the + conditions are false");

        // initializing variables
        int i = 10, j = 1;


        // Using logical NOT operator
        System.out.println("!" + " " + (i < j) + " = " + !(i < j));
        System.out.println("!" + " " + (i > j) + " = " + !(i > j));
    }

    public static void ternaryOperator() {
        int a = 10, b = 20;
        int res = (a > b) ? a : b;
        System.out.println("Ternary operator result : " + res);
    }

    public static void bitwiseOperator() {
        // initializing the values of a and b
        int a=3; // 0+2+1 or 0011 in binary
        int b=6; // 4+2+0 or 0110 in binary

        // bitwise or
        int c= a | b;

        // bitwise and
        int d= a & b;

        // bitwise xor
        int e= a ^ b;

        // bitwise not
        int f= (~a);
        System.out.println("Bitwise or | operator : " + c);
        System.out.println("Bitwise And & operator : " + d);
        System.out.println("Bitwise xor ^ operator : " + e);
        System.out.println("Bitwise not ~ operator : " + f);


        // Number to be shifted
        int x = 5;
        // Number of positions
        int n = 1;
        // Shifting x by n positions towards left using left shift operator
        int answer = x << n;
        // Print the number obtained after shifting x by n positions towards left
        System.out.println("Left shift " + x + " by " + n + " positions : " + answer);

        int z = 16;

        System.out.println("right shift " + z + " by " + 2 + " positions : " + (z >> 2));
    }


    public static void main(String args []) {
        //arithmeticOperators();
        //unaryOperators();
        //assignmentOperators();
        //relationalOperators();
        //logicalOperators();
        //ternaryOperator();
        bitwiseOperator();
    }
}
