Data Types in Java

Java data types define the type and value range of the data for the different types of variables, constants, 
method parameters, return types, etc. The data type tells the compiler about the type of data to be stored and the 
required memory. To store and manipulate different types of data, all variables must have specified data types.

Based on the data type of a variable, the operating system allocates memory and decides what can be stored in the reserved 
memory. Therefore, by assigning different data types to variables, you can store integers, decimals, or characters 
in these variables.

Data types help the compiler detect incompatible assignments and operations.
Fields and array elements receive default values, while local variables must be assigned a value before use.

syntax : dataType variableName = value;

Types of Data Types : Java data types are classified into two categories:

Primitive Data Types: Store primitive values such as integers, characters, and boolean values.
Non-Primitive Data Types: Store references to objects rather than the objects themselves.

1. Primitive Data Types : Java provides eight primitive data types. They have well-defined value ranges or sets of values, 
                          but the storage size of boolean is implementation-dependent.

Data Type       Description                         Size (bits)         Default Value       Example                       Range (inclusive)
1. byte         Signed integer                          8                       0               10                 (-128) - 127 
2. short        Signed integer                          16                      0             2000                 (-32,768) - 32,767
3. int          Signed integer                          32                      0             100000               (-2,147,483,648) - 2,147,483,647
4. long         Large signed integer                    64                      0L            7800000000L          (-9,223,372,036,854,775,808) - 9,223,372,036,854,775,807
5. float        Single-precision floating point         32                    0.0f             3.14f               1.4E-45 - 3.4028235E38
6. double       Double-precision floating point         64                    0.0d             3.14159             4.9E-324 to 1.7976931348623157E308
7. char         UTF-16 code unit                        16                  '\u0000'            'A'
8. boolean      Logical value                      Not specified              false            true

byte Data Type  : The byte data type is an 8-bit signed two's complement integer with a minimum value of -128 (-27) and a maximum value of 127 (inclusive) (27 -1). 
short Data Type : The short data type is a 16-bit signed two's complement integer, which provides a range of values from -32,768 (-215) 
                  to 32,767 (inclusive) (215 -1). Like the byte data type, the short data type is also beneficial for
                  saving memory, as it occupies less space compared to an integer, being only half the size.
int Data Type   : The int data type is a 32-bit signed two's complement integer, allowing for a wide range of values 
                  from -2,147,483,648 (-231) to 2,147,483,647 (inclusive) (231 -1). Here the integer is generally used as 
                  the default data type for integral values unless there is a concern about memory.
long Data Type  : The long data type is a 64-bit signed two's complement integer, capable of representing a vast range 
                  of values from -9,223,372,036,854,775,808 (-263) to 9,223,372,036,854,775,807 (inclusive) (263 -1). 
                  This data type is used when a wider range than int is needed, where its default value is 0L.
float Data Type : The float data type is a single-precision 32-bit IEEE 754 floating-point representation. 
                  It is particularly useful for saving memory in large arrays of floating-point numbers. 
                  Its default value is 0.0f. However, it's important to note that the float data type is not suitable 
                  for precise values, such as currency, due to potential rounding errors in floating-point arithmetic.
double Data Type: The double data type is a double-precision 64-bit IEEE 754 floating-point representation, which is 
                  generally used as the default data type for decimal values, generally the default choice. 
                  Double data type should never be used for precise values such as currency, where its default value is 0.0d.
boolean Data Type: The boolean data type represents a single bit of information and can hold one of two possible values: 
                   true or false. This data type is used for simple flags that track true/false conditions 
                   where its default value is false.
char Data Type  : The char data type is a single 16-bit Unicode character, which represents a wide range of characters 
                  from different languages and symbols. With a range '\u0000' (or 0) to '\uffff' (or 65,535 inclusive). 
                  This data type is primarily used to store individual characters.

Java Non-Primitive (Reference/Object) Data Types
The non-primitive data types are not predefined. The reference data types are created using defined constructors of the 
classes. They are used to access objects. These variables are declared to be of a specific type that cannot be changed. 
For example, Employee, Puppy, etc.

String: The string is a class in Java, and it represents the sequences of characters.
Arrays: Arrays are created with the help of primitive data types and store multiple values of the same type.
Classes: The classes are the user-defined data types and consist of variables and methods.
Interfaces: The interfaces are abstract types that are used to specify a set of methods.

The default value of any reference variable is null. A reference variable can be used to refer to any object of the 
declared type or any compatible type.

Wrapper Classes in Java : Wrapper classes represent primitive data types as objects. 
                          These classes are available in the java.lang package and do not require explicit imports.

Each of the eight primitive data types has a corresponding wrapper class.
Wrapper classes are immutable, meaning their stored values cannot be modified after creation.

Primitive Data Type         Wrapper Class 
    byte                        Byte      
    short                       Short     
    int                         Integer    
    long                        Long      
    float                       Float     
    double                      Double    
    char                        Character 
    boolean                     Boolean   


Autoboxing and unboxing are features in Java that allow us to automatically convert between primitive data types and 
their corresponding wrapper classes.
Autoboxing : Autoboxing is the automatic conversion of a primitive data type into its corresponding wrapper class object.
Primitive → Wrapper object
int x = 10; Integer obj = x;

int num = 100;
Integer number = num;

int num = 100;
Integer number = Integer.valueOf(num);

Unboxing   : Unboxing is the automatic conversion of a wrapper class object into its corresponding primitive data type.
Wrapper object → Primitive
Integer obj = 20; int y = obj;

Integer number = 100;
int num = number;

Integer number = 100;
int num = number.intValue();

Type Casting or Type Conversion in Java : Type conversion means converting one data type into another.
Type casting is a technique that is used either by the compiler or a programmer to convert one data type to another in Java. 
Type casting is also known as type conversion. For example, converting int to double, double to int, short to int, etc.
Automatic conversion is safe, while explicit casting may cause data loss.

1. Widening (Automatic) - small -> large -> int a = 10; double b = a;
    The two data types are compatible.
    When we assign a value of a smaller data type to a bigger data type.
    Widening type casting is also known as implicit type casting in which a smaller type is converted into a larger type, 
    it is done by the compiler automatically. Java does this automatically because:
    - No data loss
    - Safe conversion
    The compiler plays a role in the type conversion instead of programmers. It changes the type of the variables at the 
    compile time. Also, type conversion occurs from the small data type to large data type only.

    Type Conversion Error : 
    The type conversion error occurs when you try to assign a value of a larger data type to a variable of a smaller data type 
    without explicitly converting it.
    Java compiler performs implicit type conversion when assigning values between compatible types, 
    but it does not allow the conversion from a larger data type to a smaller one without explicit type casting.

    byte → short → int → long → float → double
             ↑
            char 


2. Narrowing (Manual) - large -> small -> double x = 10.5; int y = (int) x;
    Narrowing type casting is also known as explicit type casting or explicit type conversion which is done by the programmer 
    manually. In the narrowing type casting a larger type can be converted into a smaller type.

    This is useful for incompatible data types where automatic conversion cannot be done.
    Here, the target type specifies the desired type to convert the specified value to.

    When a programmer changes the variable type while writing the code. We can use the cast operator to change the type of the
    variable. For example, double to int or int to double.
    
    double doubleNum = (double) num;

Type promotions in Expressions :
While evaluating expressions, the intermediate value may exceed the range of operands and hence the expression value 
will be promoted. Some conditions for type promotion are:  
- Java automatically promotes each byte, short, or char operand to int when evaluating an expression.
- byte, short, char → automatically promoted to int
- If one operand is long, float or double the whole expression is promoted to long, float, or double respectively.

While evaluating expressions, the result is automatically updated to a larger data type of the operand. 
But if we store that result in any smaller data type it generates a compile-time error, due to which we need to 
typecast the result Explicitly. 


Auto boxing and unboxing link : https://chatgpt.com/c/6b2b9420-dbe4-83ee-b321-2b608dce160b