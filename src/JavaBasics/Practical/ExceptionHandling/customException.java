package JavaBasics.Practical.ExceptionHandling;

// custom checked exception
// We are creating our own exception class
class InvalidAgeException extends Exception {               // By extending Exception, our class becomes a checked exception (provided it doesn't extend RuntimeException)
    public InvalidAgeException(String msg) {                // We are creating a constructor that accepts an error message.
        super(msg);                                         // This calls the constructor of the parent class, Exception, and passes the message to it.
    }
}

// custom unchecked exception
class InsufficientBalanceException extends RuntimeException{               // Create the exception class by extending Runtime Exception
    public InsufficientBalanceException(String msg){
        super(msg);
    }
}

public class customException {

    // custom checked exception
    static void validate(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("Registration successful");
    }

    static void withdraw(int balance, int amount){                // didn't used throws because it is a Uncheck exception
        if (amount > balance){
            throw new InsufficientBalanceException("Insufficient balance.");
        }

        System.out.println("Withdrawal successful");
    }


    public static void main(String[] args) {

        // InvalidAgeException extends Exception, making it a checked exception.
        //The validate() method declares and throws the exception when the age is below 18.
        //The catch block handles the exception and displays its message.
        try {
            validate(16);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }


        // InsufficientBalanceException extends RuntimeException, making it an unchecked exception.
        //The withdraw() method throws the exception when the requested amount exceeds the available balance.
        //The compiler does not require the exception to be caught or declared.
        try {
            withdraw(5000,7000);
        }
        catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
