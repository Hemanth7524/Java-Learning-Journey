package JavaBasics.Practical.ExceptionHandling;

public class showingExceptionKeywords {

    public static void tryCatch() {
        System.out.println("Statement 1");

        try {
            System.out.println("Statement 2");

            int result = 10 / 0;

            System.out.println("Statement 3");
        }
        catch (ArithmeticException e) {
            System.out.println("Statement 4");
        }

        System.out.println("Statement 5");
    }

    public static void multipleTryCatch() {
        try {
            int[] arr = {10, 20, 30};

            System.out.println(arr[5]);

            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Arithmetic exception occurred");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }
    }

    public static void multipleExceptionsUsingSingleCatch() {
        try {
            int a = Integer.parseInt("ABC"); // NumberFormatException
            int b = 10 / 0;                  // ArithmeticException
        } catch (NumberFormatException | ArithmeticException ex) {
            System.out.println("Exception caught: " + ex);
        }
    }

    public static void nestedTryCatchblock1() {
        try {
            System.out.println("Outer try started");

            try {
                int result = 10 / 0;
            }
            catch (ArithmeticException e) {
                System.out.println("Inner catch executed");
            }

            System.out.println("Outer try continued");
        }
        catch (Exception e) {
            System.out.println("Outer catch executed");
        }

        System.out.println("Program completed");
    }

    public static void nestedTryCatchblock() {
        try {
            // Initializing array
            int a[] = { 1, 2, 3, 4, 5 };

            // Trying to print element at index 5
            System.out.println(a[4]);

            // Inner try block (try-block2)
            try {
                // Performing division by zero
                int x = a[2] / 0; // This will throw ArithmeticException
            } catch (ArithmeticException e2) {
                System.out.println("Division by zero is not possible");
            }
        } catch (ArrayIndexOutOfBoundsException e1) {
            System.out.println("ArrayIndexOutOfBoundsException");
            System.out.println("Element at such index does not exist");
        }
    }

    public static void leveltryBlock()  {
        // The innermost try block (try-block3) attempts to access an element at index 10 of the array arr[], which throws an
        // ArrayIndexOutOfBoundsException. Since there is no matching catch block for ArrayIndexOutOfBoundsException in the
        // innermost try block, the exception propagates to the next outer try block (try-block2). The try-block2 also does not
        // have a matching catch block for ArrayIndexOutOfBoundsException, so the exception propagates further to the outermost
        // try block. The outermost try block has a matching catch block for ArrayIndexOutOfBoundsException, so the control jumps
        // to this block and executes the corresponding code.
        //

        // Main try block
        try {
            // try-block2
            try {
                // try-block3
                try {
                    int arr[] = { 1, 2, 3, 4 };
                    System.out.println(arr[10]);
                } catch (ArithmeticException e) {
                    System.out.println("Arithmetic exception");
                    System.out.println(" try-block1");
                }
            } catch (ArithmeticException e) {
                System.out.println("Arithmetic exception");
                System.out.println(" try-block2");
            }
        } catch (ArrayIndexOutOfBoundsException e4) {
            System.out.print("ArrayIndexOutOfBoundsException");
            System.out.println(" main try-block");
        } catch (Exception e5) {
            System.out.print("Exception");
            System.out.println(" handled in main try-block");
        }
    }

    public static void tryCatchFinally() {
        try {
            int result = 10 / 2;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception occurred");
        }
        finally {
            System.out.println("Finally block executed");    // Normally, the finally block executes whether an exception occurs or not.
        }

        System.out.println("Program completed");
    }

    public static void main(String[] args) {
        tryCatch();
        multipleTryCatch();
        multipleExceptionsUsingSingleCatch();
        nestedTryCatchblock();
        leveltryBlock();
        nestedTryCatchblock1();
        tryCatchFinally();
    }
}
