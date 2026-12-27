package JavaBasics.Practical.OOPS;

import java.util.*;
// Implementing the Class and Objects
public class Student {

    String name;
    int age;
    int rollNumber;
    String department;

    public Student(String name, int age, int rollNumber, String department) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.department = department;
    }

    public void displayDetails() {
        System.out.println("The details of the Student ");
        System.out.println("The student name is " + name + " representing the rollnumber " + rollNumber + " and her age is " + age + " studying in the " + department+ " departement");
    }

    public static void main(String []args) {
        Student s1 = new Student("Hema", 22, 74, "CSE");
        s1.displayDetails();
    }
}
