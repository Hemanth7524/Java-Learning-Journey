package JavaBasics.Practical.OOPS.Abstraction;



abstract class Vehicle {

    abstract void start();
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts using a key");
    }
}

class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starts using a self-start button");
    }
}

class Bus extends Vehicle {

    @Override
    void start() {
        System.out.println("Bus starts using an ignition system");
    }
}


abstract class BaseClass {
    // A class can be declared abstract even if it contains only concrete methods.

    // instance variable
    int age;

    // abstract method
    abstract void display();

    // static variable
    static int num;

    // final variable
    final int constant = 3;

    // abstract void printX();   // All abstract methods should implement by the subclass otherwise it gives error

    // constructor
    BaseClass() {
        this.age = 22;
        System.out.println("No args constructor is called when a subclass object derived from the baseclass is created ");
    }

    // concrete method
    public void printA() {
        System.out.println("A");
    }

    // final method
    final void show(){
        System.out.println("Final method");
    }

    // static method
    static void show1(){
        System.out.println("Static method");
    }
}

class Derived extends BaseClass{

    /* void printX() {
        System.out.println("X");
    } */

    void display(){
        System.out.println("Derived class method");
    }
}

public class abstractClass {

    public static void main(String args[]) {
        // BaseClass b = new BaseClass(); // Compile-time error : abstract class can't be instantiated
        BaseClass b = new Derived();
        b.printA();
        b.display();
        b.show();
        System.out.println("instance variable age " + b.age);
        BaseClass.show1();
        BaseClass.num = 1;
        System.out.println("static variable num " + BaseClass.num);
        // b.constant = 10;    final variable cannot be modified
        System.out.println("final variable constant " + b.constant);


        Car car = new Car();
        Bike bike = new Bike();       // Notice that all three classes provide their own implementation of start().
        Bus bus = new Bus();        // This means the abstract class establishes what functionality subclasses should provide, while subclasses decide how that functionality works.

        car.start();
        bike.start();
        bus.start();
    }

}