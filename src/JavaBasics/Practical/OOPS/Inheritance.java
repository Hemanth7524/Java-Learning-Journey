package JavaBasics.Practical.OOPS;

// 1.Single inheritance
// Parent class
class Employee {                      // Employee is the parent class.
    int employeeId = 101;
    String name = "Hemanth";

    void displayDetails() {
        System.out.println(employeeId);
        System.out.println(name);
    }
}

// Child class
class Developer extends Employee {              // Developer is the child class.

    void writeCode() {
        System.out.println("Developer is writing code");
    }
}

// 2.Multilevel Inheritance
class Vehicle{
    void start(){
        System.out.println("Vehicle starts");
    }
}
class FourWheeler extends Vehicle{
    void wheels(){
        System.out.println("Has four wheels");
    }
}
class Car extends FourWheeler{
    void drive() {
        System.out.println("Car is driving");
    }
}

// 3. Hierarchical Inheritance
class Bus extends Vehicle{
    void transport() {
        System.out.println("Bus carries passengers");
    }
}

class Bike extends Vehicle {
    void transport() {
        System.out.println("Bike is for riding");
    }
}

// 4. Multiple inheritance
interface LandVehicle{
    default void show(){
        System.out.println("Moves on land");
    }
}
interface WaterVehicle{
    default void show(){
        System.out.println("Moves on water");
    }
}
// In Java 8, interfaces can have default methods with implementations. If a class implements multiple interfaces with the
// same default method, it must override the method or explicitly choose one using InterfaceName.super.method().
class AmphibiousVehicle implements LandVehicle, WaterVehicle{
    public void show() {
        LandVehicle.super.show();
        WaterVehicle.super.show();
    }
}

public class Inheritance  {

    public static void main(String args[]) {
        Developer emp = new Developer();               // A child class can inherit accessible fields and methods from its parent class.
        emp.displayDetails();
        emp.writeCode();

        Car car = new Car();
        car.wheels();
        car.start();

        Bus bus = new Bus();
        Bike bike = new Bike();
        bus.transport();
        bike.transport();

        AmphibiousVehicle veh = new AmphibiousVehicle();
        veh.show();
    }
}
