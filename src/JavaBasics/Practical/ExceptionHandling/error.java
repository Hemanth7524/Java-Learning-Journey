package JavaBasics.Practical.ExceptionHandling;

public class error {

    static void recursive() {
        recursive();
    }

    public static void main(String args[]) {
        recursive();
    }
}
