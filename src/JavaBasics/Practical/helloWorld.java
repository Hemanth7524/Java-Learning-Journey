package JavaBasics.Practical;

import java.util.*;

public class helloWorld {

    // The main() method serves as the entry point of the program in the traditional Java program structure.
    /*
        public − defines the scope of the main method. Being public, this method can be called by external program like JVM.
        static − defines the state of the main method. Being static, this method can be called by external program like JVM without first creating the object of the class.
        void − defines the return type of the main method. Being void, this method is not returning any value.
        main − name of the method
        String []args − arguments passed on command line while executing the java command.
     */
    public static void main(String [] args) {
        /*
            System: A predefined class in the java.lang package.
            out: A static field of the System class that represents the standard output stream.
            println(): Prints the specified value followed by a new line.
         */
        System.out.println("Hello world");
    }
}
