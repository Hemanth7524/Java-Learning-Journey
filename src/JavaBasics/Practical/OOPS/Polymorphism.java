package JavaBasics.Practical.OOPS;

// Method Overloadig
class methodOverloading {
    // We have two methods:
    // Both have the same name but different type of parameters.
    // Java identifies the method that accepts two integer arguments.
    // Java identifies the method that accepts two double arguments.
    // The compiler determines which overloaded method to call based on the arguments and available method signatures.


    // Method with 2 integer parameters
    static int Multiply(int a, int b) {
        // Returns product of integer numbers
        return a * b;
    }

    // Method 2
    // parameter length
    static int Multiply(int a, int b, int c) {
        return a*b*c;
    }


    // Method 3
    // Changing Data Types of Parameters
    // With same name but with 2 double parameters
    static double Multiply(double a, double b) {
        // Returns product of double numbers
        return a * b;
    }

    // Method 4
    // Changing the Order of Parameters
    static int Multiply(int b, int a, String name) {
        System.out.println(name );
        return (b*a);
    }

}

// Method overriding
class Animal {
    void move(){
        System.out.println("Animal is moving.");
    }
    void eat(){
        System.out.println("Animal is eating.");
    }

    static void pee() {
        System.out.println("Animal Peeing");
    }
}

class Dog extends Animal{

    static void pee() {
        System.out.println("Dog Peeing");
    }

    @Override
    void move(){
        // move method from Base class is overridden in this
        // method
        //super.move();
        System.out.println("Dog is running.");
    }
    void bark(){
        System.out.println("Dog is barking.");
    }
}

public class Polymorphism {
    public static void main(String args[]) {
        // Calling method by passing
        // input as in arguments
        System.out.println(methodOverloading.Multiply(2, 4));
        System.out.println(methodOverloading.Multiply(5.5, 6.3));
        System.out.println(methodOverloading.Multiply(2,4,2));
        System.out.println(methodOverloading.Multiply(2,2,"Hemanth"));

        Dog d = new Dog();
        d.move();
        d.eat();
        d.bark();
        Dog.pee();
    }
}
