package JavaBasics.Practical.JavaBasics;

public class function {

    // static method
    public static void greet(){
        System.out.println("Hello Geek!");
    }

    String n = "";

    // Instance method
    public void test(String n) {
        this.n = n;
    }

    public static void main(String[] args){

        // calling the method directly
        greet();
        // using the class name
        function.greet();

        // create an instance of the class
        function t = new function();

        // calling an instance method in the Test class
        t.test("Hemanth");
        System.out.println(t.n);
    }
}
