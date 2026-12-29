package JavaBasics.Practical.ExceptionHandling;

public class uncheckedException {

    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        // System.out.println(a / b);    // handling using try-catch block is optional4

        try {
            System.out.println(a/b);
        }
        catch (ArithmeticException e) {
            // e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }
}
