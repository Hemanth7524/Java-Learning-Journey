package JavaBasics.Practical.OOPS;


class Parent{
    // Final method
    final void display(){
        System.out.println("Final method");
    }
}

class Child extends Parent{
    // display() cannot be overridden here
}

// final class cannot be extended
final class finalClass{
    void display(){
        System.out.println("Student class");
    }
}

public class finalKeyword {
    public static void main(String[] args){
        final double PI;
        PI =  3.14159;
        System.out.println("Value of PI: " + PI);

        // PI = 3.14; // Compile-time error // The variable PI is initialized with a value that cannot be reassigned. Attempting to assign another value causes a compile-time error.

        final StringBuilder sb = new StringBuilder("Geeks");

        // Modify the existing object
        sb.append("ForGeeks");
        System.out.println(sb);

        // sb = new StringBuilder("Java"); // Error   //  The append() method modifies the existing StringBuilder object. The final keyword prevents reassignment of sb, not modification of the object.

        Child obj = new Child();    // The Child class inherits the final display() method from Parent and can invoke it without overriding its implementation.
        obj.display();
    }
}
