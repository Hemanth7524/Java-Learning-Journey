package JavaBasics.Practical.JavaBasics;

public class controlFlow {

    public static void ifStatement() {
        int i = 10;
        // using if statement
        if (i < 15){
            System.out.println(i + " is less than 15");
        }
        System.out.println("Outside if-block");
        // both statements will be printed
    }

    public static void ifElseStatement() {
        int n = 10;
        // using if-else statement
        if (n > 5) {
            System.out.println("The number is greater than 5.");
        } else {
            System.out.println("The number is 5 or less.");
        }
    }

    public static void nestedIf() {
        int a = 10;
        int b = 20;

        // Outer if condition
        if (a == 10) {

            // Inner if condition
            if (b == 20) {
                System.out.println("GeeksforGeeks");
            }
        }
    }

    public static void ifelseifLadder() {
        long i = 20;

        if (i == 10)
            System.out.println("i is 10");
        else if (i == 15)
            System.out.println("i is 15");
        else if (i == 20)
            System.out.println("i is 20");
        else
            System.out.println("i is not present");
    }

    public static void switchStatement() {
        //long size = 2;
        Integer size = 2;
        int x = 1, y = 1;
        switch (size) {  // Extract primitive value for switch // switch variable can be consists of variable
            default:
                System.out.println("Invalid size number");   // default can we write at anywhere
            case 1:
                System.out.println("Extra Small");
                break;
            case 2:
                System.out.println("Small");
                break;
            case 3:
                System.out.println("Medium");
                break;
            //case (x + y): // case variable can't be variable
            case 4 :
                System.out.println("Large");
                break;
            case 5:
                System.out.println("Extra Large");
                break;

        }
    }

    public static void forLoop() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
        System.out.println("Loop has ended.");
    }

    public static void whileLoop() {
        int c = 1;

        // While loop to print numbers from 1 to 5
        while (c <= 5) {

            System.out.println(c);

            // Increment the counter
            c++;
        }
    }

    public static void doWhileLoop() {
        int c = 0;
        do {

            // Body of loop that will execute minimum 1 time for sure no matter what
            System.out.println("Print Statement");
            c++;
        }
        // Checking condition
        // Note: It is being checked after minimum 1 iteration
        while (c < 0);
    }

    public static void forEachLoop() {
        int[] arr = {125, 132, 95, 116, 110};
        int maximum = arr[0];

        for (int value : arr) {
            if (value > maximum) {
                maximum = value;
            }
        }
        System.out.println("the value from the for each loop : " + maximum);
    }

    public static void continueAndBreak() {
        // For loop for iteration
        for (int i = 0; i <=5; i++) {
            // Check condition for continue
            // skip the execution of loop when i==3
            if (i == 3) {
                System.out.println("skipped the " + i + " iteration");
                continue;
            }

            if(i == 4) {
                System.out.println("breaked the loop at " + i + " iteration");
                break;
            }
            System.out.print(i + " ");
        }

        int c = 0;
        // While loop for iteration
        while (c <= 5) {
            // Continue used when c==3
            if (c == 3) {
                c++;
                continue;
            }
            System.out.print(c + " ");
            c++;
        }
    }

    public static void labeledBreak() {
        boolean t = true;

        // label first
        first: {
            second: {
                third: {
                    System.out.println("Before break statement");

                    if (t) {
                        break second;  // Exits the second label block
                    }

                    System.out.println("This won't execute.");
                }
                System.out.println("This won't execute.");
            }
            System.out.println("After second block.");
        }
        /*
            Explanation: The program enters the first labeled block. It moves into the second labeled block and then into the
            third labeled block. When t is true, the break second; exits the second block by skipping all further code within it.
            The program then prints "After second block."
        */


    }

    public static void main(String args[]) {
        //ifStatement();
        //ifElseStatement();
        //nestedIf();
        //ifelseifLadder();
        //switchStatement();
        //forLoop();
        //whileLoop();
        //doWhileLoop();
        //forEachLoop();
        //continueAndBreak();
        labeledBreak();
    }
}
