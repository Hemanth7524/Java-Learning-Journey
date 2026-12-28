package JavaBasics.Practical.OOPS;

import java.awt.desktop.ScreenSleepEvent;

public class Encapsulation {

    // Private variable
    private int age;

    // Getter method
    public int getAge(){
        return age;
    }

    // Setter method with validation
    public void setAge(int age){
        if (age > 0) {
            this.age = age;
        }else{
            System.out.println("Invalid age");
        }
    }

    public static void main(String args[]) {
        Encapsulation obj = new Encapsulation();

        // The age variable is private and can be accessed through the getter and setter methods. The setter validates the input
        // and prevents negative values from changing the existing age.
        System.out.println(obj.getAge());
    }
}
