package JavaBasics.Practical;

import java.util.*;

public class variableTypes {

    // expense  variable is a private static variable
    private static double expense;

    // DEPARTMENT is a constant
    public static final String DEPARTMENT = "Development ";

    // this instance variable is visible for any child class.
    public String name;
    // salary  variable is visible in variableTypes class only.
    private double salary;

    // The name variable is assigned in the constructor.
    public variableTypes (String empName) {
        name = empName;
    }

    // The salary variable is assigned a value.
    public void setSalary(double empSal) {
        salary = empSal;
    }

    // This method prints the employee details.
    public void printEmp() {
        System.out.println("Instance variables");
        System.out.println("name  : " + name );
        System.out.println("salary :" + salary);
    }

    public void pupAge() {
        // Here, age is a local variable. This is defined inside pupAge() method and its scope is limited to only this method.
        int age = 0;
        age = age + 7;
        System.out.println("Local variable");
        System.out.println("Puppy age is : " + age);
    }

    public static void main(String args[]) {
        variableTypes obj = new variableTypes("Hema");
        obj.setSalary(10000);
        obj.printEmp();
        obj.pupAge();
        System.out.println("Static variables");
        expense = 1000;
        System.out.println(DEPARTMENT + "average salary:" + expense);
    }
}
