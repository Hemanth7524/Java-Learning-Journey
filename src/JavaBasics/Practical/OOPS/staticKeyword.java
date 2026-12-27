package JavaBasics.Practical.OOPS;

public class staticKeyword {
    // static inner class
    static class Inner{
        void show(){
            System.out.println("Static Nested Class");
        }
    }

    // static block executes when class is loaded into the memory by jvm
    static {
        System.out.println("Static block 1");
    }

    //static variable
    static String company = "Cognizant";  // static variable or class variable which shares the same value for all the objects

    static {
        System.out.println("Static block 2");
    }


    // - employeeId is an instance variable.
    //   - Each object gets its own separate copy.
    // - Changing the value in e1 doesn't affect e2.
    int employeeId;

    //static method
    public static void displayCompany() {
        System.out.println(company); // A static method can access a static variable
        //System.out.println(employeeId); // A static method cannot access a instance variable
    }

    public static void main(String args[]) {
        staticKeyword e1 = new staticKeyword();
        staticKeyword e2 = new staticKeyword();

        e1.employeeId = 101;
        e2.employeeId = 102;

        System.out.println(e1.employeeId);
        System.out.println(e2.employeeId);
        System.out.println(staticKeyword.company); // We are accessing the static variable using the class name.
        staticKeyword.displayCompany();       // Called using classname

        // Create nested class object
        staticKeyword.Inner obj = new staticKeyword.Inner(); // The Inner class can be instantiated without creating an object of Outer.
        obj.show();
    }
}
