package JavaBasics.Practical.OOPS.Abstraction;

// Interface
interface Payment {
    void pay(int amount);                   // Payment declares the pay(int amount) method.
}

// UPI payment implementation
class UPIPayment implements Payment{
    public void pay(int amount){
        System.out.println("Paid " + amount + " using UPI");
    }
}

// Card payment implementation
class CardPayment implements Payment{
    public void pay(int amount){
        System.out.println("Paid " + amount + " using Card");
    }
}

interface demo {

    // Interface variables are constants
    int MAX_SPEED = 120;               // equivalent to    public static final int MAX_SPEED = 120;'

    // abstract method
    void printAbstractMethod();        // Methods without a body.

    // default method
    default void printDefaultMethod() {
        System.out.println("Default method");
        message();
    }

    // static method
    static void printStaticMethod() {
        System.out.println("Static method");

    }

    // private method
    private void message() {
        System.out.println("private method");
    }
}

class demoImpl implements demo {

    public void printAbstractMethod() {

        System.out.println("This is an abstract method");
    }
}

public class interfaceImplementaion{
    public static void main(String[] args){
        Payment p1 = new UPIPayment();
        p1.pay(500);
        Payment p2 = new CardPayment();            // UPIPayment and CardPayment provide their own implementations.
        p2.pay(1000);                       // The interface reference allows both objects to be accessed using the same type.


        demo obj = new demoImpl();
        System.out.println(demo.MAX_SPEED);

        obj.printAbstractMethod();
        obj.printDefaultMethod();
        demo.printStaticMethod();
    }
}