Exception Handling : Exception handling in Java is a mechanism used to handle unexpected conditions during program execution. 
It allows programs to respond to exceptions using appropriate error-handling logic.
Exception handling is a mechanism in Java used to handle runtime problems so that the normal flow of program execution can be maintained.
Separates exception-handling code from normal program logic.
Supports checked and unchecked exceptions through Java's exception-handling mechanism.

Java Exception Hierarchy
In Java, all exceptions and errors inherit from the Throwable class. Its two main subclasses are Exception and Error.

                                    Object
                                      |
                                  Throwable 
                                      |
                     _____________________________________    
                    |                                     |
                   Error                               Exception
                    |                                     |
                Unchecked                         __________________
                                                 |                  |
                                               Runtime          Compile Time
                                                 |                  |
                                             Unchecked           Checked


Throwable : Throwable is the superclass of all errors and exceptions in Java.
It represents situations that can be thrown using Java's exception mechanism.

Error : Errors generally represent serious problems that applications usually cannot recover from.
Examples:
Error	                 Meaning
OutOfMemoryError	JVM runs out of available memory
StackOverflowError	Stack memory becomes exhausted

Errors and exceptions are different. We generally don't try to handle serious JVM errors using ordinary exception-handling logic.

Exception : 
An exception represents an abnormal condition that occurs during program execution and that an application may be able to handle.

Types of Exceptions
Java exceptions are classified into two types based on whether the compiler requires them to be handled or declared.

1. Checked Exceptions
   Checked exceptions are verified by the compiler at compile time. The programmer must either handle them using a try-catch 
   block or declare them using the throws keyword.
   - Handle it using try-catch, or
   - Declare it using throws.
   Commonly occur during file handling, database operations, and other external operations.
   Examples include IOException, SQLException, and ClassNotFoundException.
2. Unchecked Exceptions
   Unchecked exceptions are not subject to compile-time handling requirements. They usually occur due to programming mistakes or invalid operations during execution.
   Handling them using try-catch is optional.
   Examples include ArithmeticException, NullPointerException, and ArrayIndexOutOfBoundsException.


try-catch block : A try-catch block in Java is used to handle exceptions that occur during program execution. 
It allows the program to respond to errors without terminating unexpectedly when the exception is handled.
The try block contains code that may throw an exception.
The catch block handles an exception when its type matches the specified exception class.
Syntax : 
try{
    // Code that may throw an exception
}catch (ExceptionType e){
    // Code to handle the exception
}

Java executes statements inside the try block.
If an exception occurs, the remaining statements in that try block are skipped.
Java checks whether the associated catch block matches the exception type.
If a matching handler is found, its statements execute.
After the exception is handled, execution continues after the try-catch statement.
If no matching handler is found, the exception propagates to the calling method, where another handler may catch it.

exception object : 
Whenever an exception occurs, the JVM creates an exception object containing information about the exceptional situation.

1. try block : A try block is used to enclose code that might generate an exception during execution.
   A try block must be followed by at least one catch block or a finally block, unless it uses the try-with-resources form.
    synatx : 
    try {
        // Code that might generate an exception
    }
2. catch block : A catch block is used to handle an exception generated inside the associated try block.
   catch receives and handles the matching exception.
   When an exception occurs inside a try block, the remaining statements in that try block are skipped. Java searches for a matching catch block.
   Multiple Catch Block : In Java, exception handling allows a program to deal with runtime errors gracefully. 
   Sometimes, a single try block can throw different types of exceptions, and Java provides two ways to handle such scenarios:
   - Using multiple catch blocks (Java 6 and earlier)
   Each catch block handles a different type of exception.
   Always place more specific exception types before their parent exception types.
   - Using a single catch block to handle multiple exceptions (Java 7 and later)
   Single Catch Block to handle multiple Exceptions
   The exception parameter ex is implicitly final in a multi-catch block.
   Starting from Java 7, Java introduced the multi-catch feature, allowing a single catch block to handle multiple exception types using the pipe (|) operator. This enhancement:
   Note: The exception parameter ex is implicitly final in a multi-catch block.
   Multi-catch is allowed only from Java 7 onwards.
   All exception types must be separated using the pipe symbol |.
   Parent and child exceptions cannot be combined in a multi-catch block.
   Nested try-catch blocks : In Java, we can use a try block within another try block. This is called nested try blocks. 
   Each time a try statement is entered, the context of that exception is pushed onto a stack. If an exception occurs in the 
   inner try block and is not caught by its corresponding catch block, the exception propagates to the outer try block. T
   this process continues until the exception is either caught or reaches the default exception handler.
   Nested try blocks are useful for handling exceptions at different levels of code.
   If an exception occurs in a parent try block, the control jumps directly to the matching catch block in the parent or outer 
   try block, and any nested try blocks are skipped.
   If an exception occurs in an inner try block and is not caught, it propagates to the outer try block.
   //Note: If an exception occurs in a parent try block, the control jumps directly to the matching catch block in the parent 
   or outer try block, and any nested try blocks are skipped.
   Rule	                    Explanation
   try alone	            Not allowed
   try + catch	            Allowed
   try + finally	        Allowed
   try + multiple catch	    Allowed
   Multiple catch blocks	Allowed
   Nested try-catch	        Allowed
   One exception in try	    Remaining try statements are skipped
   Catch ordering	        Child exception before parent exception
3. Finally Block : The finally block in programming, commonly used in languages like Java and C#, is a block of code that is 
   executed regardless of whether an exception is thrown or not. It is typically used in conjunction with a try-catch block to 
   ensure certain cleanup or finalization tasks are performed, such as closing resources like files or database connections.
   A finally block is the final part of a try-catch construct and is optional. The instruction contained in the last block is 
   always executed, regardless of whether an error occurs or not. This makes it suitable for cleanup actions such as file 
   closure and resource freeing, which preserve programme integrity in the case of a mistake.
   Purpose of the Finally Block:
   Guaranteed Execution: The finally block's principal function is to ensure that certain code runs regardless of what happened 
     in the try block. Even if an error occurs, the code within the finally block will continue run.
   Resource Cleanup: It is often employed for cleanup tasks such as closing files, disconnecting database connections, 
     and freeing up resources in memory. This guarantees that resources are maintained and released correctly, even if an error
     disrupts the regular flow of execution.
   State Restoration: In some cases, the finally block is used to restore the state of objects or revert changes made during 
    the try block. This ensures that the program leaves no trace of its failed attempt and returns to a consistent state.
   Finalization: Certain actions need to be performed regardless of whether an operation succeeds or fails. The finally block 
    is the ideal place to include such finalization tasks, ensuring that critical operations are completed regardless of the outcome.
   Exception Handling Flow:
   Try Block Execution: The code within the try block is executed.
   Exception Occurrence Check: If an error or exception occurs during the execution of the try block, it's caught.
   Catch Block Execution: Control moves to the corresponding catch block, where the exception is handled.
   Finally Block Execution: Regardless of whether an exception occurred or not, the code within the finally block is executed.
   Propagation: If the exception cannot be handled in the catch block, it propagates up the call stack.
   Higher-Level Handling: The exception may be caught and handled by higher-level code or the default handler.
   Cleanup: Finally, any cleanup tasks specified in the finally block are executed before the program continues its normal flow of execution.
   Note : Normally, finally executes even when a return statement is encountered inside try or catch.
   System.exit(0) requests termination of the JVM. Therefore, normal execution doesn't reach finally.
throw and throws in Java : In Java, throw and throws are keywords used to manage exceptions. The throw keyword explicitly 
throws an exception, while throws declares exceptions that a method or constructor may propagate to its caller.
throw transfers control to an exception handler or propagates the exception.
throws specifies exception types in a method or constructor declaration.

4. throw Keyword : The throw keyword is used to explicitly throw an exception from a method or block of code. 
   It supports both built-in and user-defined exceptions.
   Normally, an exception occurs because of an invalid operation, such as dividing by zero.
   But sometimes, we want to check a condition ourselves and generate an exception when that condition is not satisfied.
   We can throw different exception objects based on different conditions.
   Syntax : throw new ExceptionType("message");
   we throw checked exceptions using throw : Java requires us to either handle it using try-catch or declare it using throws.

5. throws Keyword : The throws keyword is used in a method or constructor declaration to specify exceptions that may be 
   propagated to the caller.
   It is primarily used to declare checked exceptions.
   A caller must catch a checked exception or declare it using throws, unless it is already handled.
   syntax : returnType methodName() throws ExceptionType{
                // Method body
            }
   The throws keyword is used in a method declaration to indicate that the method may pass one or more exceptions to its caller.
   A method tells the caller:
   "I might produce this exception. I am not handling it here. You must handle it or pass it further."
   We can declare throws in a method without using try-catch inside that method.
   We can declare multiple exception types separated by commas.
   returnType methodName() throws Exception1, Exception2 {
       // Code
   }
   We can declare unchecked exceptions using throws as well.
   - Checked exceptions: Must be handled or declared.
   - Unchecked exceptions: Handling or declaring is optional.

6. User-Defined Custom Exception : A user-defined custom exception is an exception class created by a programmer to represent 
   application-specific errors, such as insufficient account balance or invalid registration age.
   Custom exceptions can be checked or unchecked.
   They allow callers to identify and handle specific error conditions separately.
   A custom exception is an exception class created by a programmer to represent application-specific or business-specific 
   exceptional situations.
   Create a class extending Exception or RuntimeException.
   Optionally, define a constructor that accepts an error message and passes it to the parent class using super(message).
   Use the throw keyword to raise the exception when an error occurs.
   Syntax : class CustomException extends Exception {
                public CustomException(String message) {
                    super(message);
                }
             }
   1. Custom Checked Exceptions : To create a custom checked exception, we extend the Exception class.
      A checked custom exception is suitable when the caller is expected to handle or propagate an application-specific error.
   2. Custom Unchecked Exceptions : To create a custom unchecked exception, we extend RuntimeException instead of Exception.
      An unchecked custom exception can represent invalid operations or violations of application rules without requiring explicit exception handling.

7. Try-with-resources : The try-with-resources statement automatically closes resources such as files, database connections and 
    sockets after execution. Introduced in Java 7, it simplifies resource management and helps prevent resource leaks.
   Supports resources that implement the AutoCloseable interface, including Closeable.
   Eliminates the need for a separate finally block to close resources manually.
   Instead of manually closing the resource inside finally, Java handles it automatically.
   Syntax : try (ResourceType resource = new ResourceType()) {
                // Use the resource
            } catch (ExceptionType e) {
                 // Handle the exception
            }
   ResourceType: A class that implements the AutoCloseable interface.
   resource: The resource declared and initialized inside the parentheses.
   try: Contains statements that use the resource.
   catch: Handles exceptions that occur during resource initialization, usage, or closure.
   Resources are initialized from left to right before the try block executes.
   The try block performs operations using the initialized resources.
   Resources are automatically closed in reverse order of initialization, even if an exception occurs.
   Associated catch and finally blocks execute after the resources have been closed, when applicable.
   Try-with-resources works with the AutoCloseable interface. AutoCloseable is an interface in the java.lang package.
   public interface AutoCloseable {
       void close() throws Exception;
   }
   Classes that implement this interface provide a close() method.
   When you use an eligible resource in try-with-resources, Java automatically invokes its close() method when the try block finishes.
   For example, FileReader implements Closeable, and Closeable extends AutoCloseable.
   That is why FileReader can be used in try-with-resources.
   We can declare multiple resources inside the same try-with-resources statement. Multiple resources are closed in the reverse order of their declaration.

Chatgpt link : https://chatgpt.com/c/6b3331c7-f0cc-83e8-98f4-fb36e1f6627a

pending :
Exception propagation in depth
Exception handling with method overriding
Exception chaining
Best practices and interview questions