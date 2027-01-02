Identifiers in Java

An identifier in Java is a name assigned to programming elements such as variables, classes, methods, packages and interfaces.

Identifiers are case-sensitive and support Unicode characters.
Meaningful identifiers improve code readability and maintainability.

Rules For Naming Java Identifiers
1. Identifiers can contain Unicode letters, digits, dollar signs ($), underscores (_) and other permitted Unicode characters.
2. An identifier cannot begin with a digit.
3. Spaces and symbols such as @, # and - are not allowed.
4. Identifiers are case-sensitive. For example, name and Name are different identifiers.
5. Reserved keywords and literals (true, false and null) cannot be used as identifiers.
6. A single underscore (_) cannot be used as an identifier from Java 9 onward.
7. Java does not specify a fixed maximum length for identifiers.

Note: Java has 53 reserved words (including 50 keywords and 3 literals), that are not allowed to be used as identifiers.

Examples of Valid Identifiers :
myVariable
MYVARIABLE
x
x1
_myVariable
$myVariable
sumOfArray
geeks123

Literals in Java :

In Java, a Literal is a value of boolean, numeric, character, or string data.
Any constant value that can be assigned to the variable is called a literal.

Types of Literals in Java
Java supports the following types of literals:

1. Integral Literals in Java : For Integral data types (byte, short, int, long), we can specify literals in four ways, which are listed below:

1.1 Decimal literals (Base 10): In this form, the allowed digits are 0-9.
int x = 101;
1.2 Octal literals (Base 8): In this form, the allowed digits are 0-7.
// The octal number should be prefix with 0.
int x = 0146;
1.3 Hexadecimal literals (Base 16): In this form, the allowed digits are 0-9, and characters are a-f.
We can use both uppercase and lowercase characters, as we know that Java is a case-sensitive programming language, but here Java is not case-sensitive.
// The hexa-decimal number should be prefix
// with 0X or 0x.
int x = 0X123Face;
1.4. Binary literals: From 1.7 onward, we can specify literal value even in binary form also, allowed digits are 0 and 1.
Literals value should be prefixed with 0b or 0B.
int x = 0b1111;

2. Floating-Point Literal in Java :
   For Floating-point data types, Java supports decimal as well as hexadecimal floating-point literals.
   Octal floating-point literals are not supported.
   2.1 Decimal literals(Base 10): In this form, the allowed digits are 0-9.
   double d = 123.456;

3. Char Literals in Java : For char data types, we can specify literals in four ways which are listed below:

3.1 Single quote: We can specify literal to a char data type as a single character within the single quote.
char ch = 'a';
3.2 Char literal as Integral literal: we can specify char literal as integral literal, which represents the Unicode
value of the character, and that integral literal can be specified either in Decimal, Octal, and Hexadecimal forms.
But the allowed range is 0 to 65535.
char ch = 062;  // Octal literal representing character with Unicode code 50 (which is '2')
3.3 Unicode Representation: We can specify char literals in Unicode representation ‘\uxxxx’.
Here xxxx represents 4 hexadecimal numbers.
char ch = '\u0061';// Here /u0061 represent a.
3.4 Escape Sequence: Every escape character can be specified as char literals.
char ch = '\n';

4. String Literals in Java : Any sequence of characters within double quotes is treated as String literals.
   String s = "Hello";

5. Boolean Literals in Java : Only two values are allowed for Boolean literals, i.e., true and false.
   boolean b = true;
   boolean c = false;

Keywords in Java :

Java keywords are predefined words that have special meanings in the Java language. They define program structure,
data types, control flow, access permissions and other language features.

Reserved keywords cannot be used as identifiers, such as variable, method or class names.
Contextual keywords have special meanings only in specific syntactic contexts.

Types of Keywords :
1. Reserved Keywords
   Reserved keywords have fixed meanings in Java and cannot be used as identifiers, regardless of where they appear
   in the program.

2. Contextual Keywords
   Contextual keywords have special meanings only in particular language constructs.
   Outside those contexts, some may be used as identifiers, subject to Java's naming restrictions.

1. Data type keywords : These keywords specify primitive data types or indicate that a method returns no value.

1. boolean : Represents a Boolean value, true or false.
2. byte    : Declares an 8-bit signed integer.
3. short   : Declares a 16-bit signed integer.
4. int     : Declares a 32-bit signed integer.
5. long    : Declares a 64-bit signed integer.
6. float   : Declares a 32-bit floating-point value.
7. double  : Declares a 64-bit floating-point value.
8. char    : Declares a 16-bit UTF-16 code unit.
9. void    : Indicates that a method does not return a value.

2. Control Flow Keywords : These keywords control decisions, loops, and execution flow.

1. if            : Executes code when a condition is true.
2. else          : Provides an alternative branch to an if statement.
3. switch        : Selects execution based on a value or pattern.
4. case          : Defines a branch in a switch construct.
5. default       : Defines a fallback branch in a switch construct.
6. for           : Executes a loop, often with initialization and iteration.
7. while         : Repeats a block while a condition is true.
8. do            : Executes a loop body before checking its condition.
9. break         : Terminates an enclosing loop or switch statement.
10. continue     : Skips to the next iteration of a loop.
11. return       : Exits a method or returns a value.

3. Exception Handling and Assertion Keywords : These keywords help handle exceptional conditions and verify assumptions.

1. try          : Defines a block for exception handling or resource management.
2. catch        : Handles an exception from an associated try statement.
3. finally      : Defines cleanup code that normally executes after a try statement.
4. throw        : Explicitly throws an exception.
5. throws       : Declares exception types a method or constructor may throw.
6. assert       : Checks an assumption when assertions are enabled.

4. Object-Oriented Keywords : These keywords support classes, objects, inheritance, and object-oriented behavior.

1. class            : Declares a class.
2. interface        : Declares an interface.
3. extends          : Specifies class inheritance or interface extension.
4. implements       : Specifies interfaces implemented by a class.
5. new              : Creates objects or arrays.
6. this             : Refers to the current object or another constructor in the same class.
7. super            : Refers to superclass members or invokes a superclass constructor.
8. abstract         : Declares an abstract class or method.
9. final            : Restricts reassignment, overriding, or inheritance, depending on its use.
10. static          : Declares a member or construct associated with a class rather than an instance, where applicable.
11. enum            : Declares an enumeration type.
12. instanceof      : Tests whether a reference matches a specified type or pattern.

5. Access Control Keywords : These keywords specify the accessibility of classes and their members.

1. public        : Allows access wherever the declaration is accessible under Java's access rules.
2. protected     : Allows access within the package and qualifying subclass contexts.
3. private       : Restricts access to the enclosing top-level class or interface and its nested declarations.

6. Package and Import Keywords : These keywords organize Java code and make types or members available through imports.

1. package     : Declares the package containing a compilation unit.
2. import      : Imports types, static members, or modules where supported.

7. Multithreading and Synchronization Keywords : These keywords support synchronization and visibility between threads.

1. synchronized : Uses an object's monitor to provide mutual exclusion.
2. volatile     : Provides specified visibility and ordering guarantees for field accesses.

8. Other Modifier Keywords : These keywords provide additional declarations and behaviors.

1. transient : Marks an instance field to be excluded from default Java object serialization.
2. native    : Declares a method implemented outside Java through a native interface.
3. strictfp  : An obsolete modifier retained for compatibility; it has no effect on modern Java floating-point evaluation.

9. Reserved but Unused Keywords : The following keywords are reserved even though they are not used for ordinary Java program constructs.

1. const : Reserved but not used in Java.
2. goto  : Reserved but not used in Java.

10. Unnamed Variables and Patterns
    _    Used for unnamed variables and patterns in supported contexts. It cannot be used as an identifier.

Java Contextual Keywords List : The following table lists contextual keywords and their usage.

1. var        : Enables local variable type inference.
2. record     : Declares a record class.
3. sealed     : Restricts which types can directly extend or implement a class or interface.
4. non-sealed : Allows further extension of an eligible subclass or subinterface of a sealed type.
5. permits    : Specifies the permitted direct subclasses or subinterfaces of a sealed type.
6. yield      : Produces a value from a switch expression branch.
7. when       : Introduces a guard condition in a pattern-based switch case.
8. module     : Declares a Java module.
9. open       : Declares an open module.
10. requires  : Declares a module dependency.
11. transitive: Makes a module dependency readable to modules that depend on the current module.
12. exports   : Makes a package available to other modules.
13. opens     : Makes a package available for reflective access at runtime.
14. uses      : Declares a service dependency.
15. provides  : Declares a service implementation provided by a module.
16. with      : Specifies service provider implementations.
17. to        : Specifies target modules in qualified exports or opens directives.

Java Comments : Java comments are text notes written in the code to provide an explanation about the source code.
The comments can be used to explain the logic or for documentation purposes. The compiler does not compile the comments.

In Java, there are three types of comments:

Single-line comments
Multiline comments
Documentation comments

1. Single Line Comment (//)

The single-line comment is used to add a comment on only one line and can be written by using the two forward slashes (//).
These comments are the most used commenting way.
The single line comments are the most used commenting way to explain the purpose (or to add a text note) of the line.

2. Multiline Comment (/* */)
   The multiline (or, multiple-line) comments start with a forward slash followed by an asterisk (/*) and end with an
   asterisk followed by a forward slash (*/) and they are used to add comment on multiple lines.
   The multiline comments are very useful when we want to put a long comment spreading across multiple lines or
   to comment out the complete code.

3. Documentation Comment (/** */)
   The documentation comments are used for writing the documentation of the source code.
   The documentation comments start with a forward slash followed by the two asterisks (/**), end with an asterisk
   followed by a backward slash (*/), and all lines between the start and end must start with an asterisk (*).
   The documentation comments are understood by the Javadoc tool and can be used to create HTML-based documentation.

Variables in Java : Variables in Java are named storage locations that hold data during program execution.
Each variable has a type that determines the values it can hold and the operations that can be performed on it.

                    Variables can be accessed and updated throughout their scope, subject to language rules.
                    Local variables must be assigned a value before they are used.

Declaration : A declaration introduces a variable and specifies its type and name.
dataType variableName;

Initialization : Initialization gives a variable its first value. You can initialize a variable when you declare it.
dataType variableName = value;

Types of variables : 

1. Java Local Variables :
- Local variables are declared in methods, constructors, or blocks.
- Local variables are created when the method, constructor or block is entered and the variable will be destroyed 
  once it exits the method, constructor, or block.
- Access modifiers cannot be used for local variables.
- Local variables are visible only within the declared method, constructor, or block.
- Local variables are implemented at stack level internally.
- There is no default value for local variables, so local variables should be declared and an initial value 
  should be assigned before the first use.

2. Java Instance Variables
- Instance variables are declared in a class, but outside a method, constructor or any block.
- It belongs to an individual object (instance) of the class.
- When a space is allocated for an object in the heap, a slot for each instance variable value is created.
- Instance variables are created when an object is created with the use of the keyword 'new' 
  and destroyed when the object is destroyed.
- Instance variables hold values that must be referenced by more than one method, constructor or block, 
  or essential parts of an object's state that must be present throughout the class.
- Instance variables can be declared in class level before or after use.
- Access modifiers can be given for instance variables.
- The instance variables are visible for all methods, constructors and block in the class. 
  Normally, it is recommended to make these variables private (access level). 
  However, visibility for subclasses can be given for these variables with the use of access modifiers.
- Instance variables have default values. For numbers, the default value is 0, for Booleans it is false,
  and for object references it is null. Values can be assigned during the declaration or within the constructor.
- Instance variables can be accessed directly by calling the variable name inside the class. 
  However, within static methods (when instance variables are given accessibility), 
  they should be called using the fully qualified name. ObjectReference.VariableName.

3. Java Class/Static Variables :
- Class variables also known as static variables are declared with the static keyword in a class, 
  but outside a method, constructor or a block.
- There would only be one copy of each class variable per class, regardless of how many objects are created from it.
- Static variables are rarely used other than being declared as constants. 
  Constants are variables that are declared as public/private, final, and static. 
  Constant variables never change from their initial value.
- Static variables are stored in the static memory. It is rare to use static variables other than declared 
  final and used as either public or private constants.
- Static variables are created when the program starts and destroyed when the program stops.
- Visibility is similar to instance variables. However, most static variables are declared public 
  since they must be available for users of the class.
- Default values are same as instance variables. For numbers, the default value is 0; for Booleans, it is false; 
  and for object references, it is null. Values can be assigned during the declaration or within the constructor.
  Additionally, values can be assigned in special static initializer blocks.
- Static variables can be accessed by calling with the class name ClassName.VariableName.
- When declaring class variables as public static final, then variable names (constants) are all in upper case. 
  If the static variables are not public and final, the naming syntax is the same as instance and local variables.

Methods in java : A method in Java is a block of code that performs a specific task. Methods help organize programs into smaller, 
reusable units.
Methods can accept parameters and return values.
Methods are declared inside classes or interfaces.

Modifier: Specifies the method's accessibility or other properties, such as public or static.
Return Type: Specifies the type of value returned by the method. Use void if no value is returned.
Method Name: Identifies the method and is used to call it.
Parameters: Define the inputs accepted by the method.
Method Body: Contains the statements executed when the method is called.

1. Predefined Methods : Predefined methods are provided by the Java standard library and can be used directly in a program.
    Ex : Math.sqrt(25);
         Math.max(10, 20);
         Math.abs(-15);
2. User-Defined Methods : User-defined methods are created by programmers to perform specific tasks based on application requirements.
    Ex : int add(int a, int b) {
             return a + b;
         }
    Instance method: Belongs to an object and can access instance and static members of its class.
    An instance method belongs to an object of a class and requires an instance to be called. 
    It can access and modify the object’s instance variables and can also call other instance or static methods.
    Can access and modify instance variables (object state).
    Can accept parameters and return a value.
    Can call other instance methods or static methods.
    Supports encapsulation and object-oriented design.
    Follows the divide-and-conquer principle in larger applications.
    
    Static Method :  the static keyword is used to create methods that belongs to the class rather than any specific instance of 
    the class. Any method that uses the static keyword is referred to as a static method.
    A static method in Java is associated with the class, not with any object or instance.
    It can be accessed by all instances of the class, but it does not rely on any specific instance.
    Static methods can access static variables directly without the need for an object.
    They cannot access non-static variables (instance) or methods directly.
    Static methods can be accessed directly in both static and non-static contexts.

    Method Signature : A method signature consists of the method name and its parameter types in their declared order. 
    Generic methods also include type parameters in their signatures.    
    The method signature is add(int, int).
    The return type, parameter names, access modifiers and declared exceptions are not part of the method signature.
    Method Call Stack : The method call stack is a runtime structure used by the JVM to manage method execution. 
    It follows the Last-In-First-Out (LIFO) principle.
    Each method invocation creates a stack frame containing local variables and execution-related information.
    When the method completes, its frame is removed, and control returns to the caller.
    Naming :
    Use meaningful names that describe an operation.
    Begin method names with a lowercase letter.
    Follow camelCase for multi-word names, such as calculateSum().
    Methods can share the same name with different parameter lists through method overloading.
 
Access Modifiers : Access modifiers control the visibility of classes, constructors, methods, and fields. 
They help implement encapsulation by restricting access to different parts of a program.

The public modifier allows access from any class where the declaring type is accessible.
Protected modifier accessible within the same package and by subclasses.
Private modifier accessible only within the same class.
Default modifier accessible only within the same package.

Types of Access Modifiers : Java provides four access levels, each with different rules for accessing classes and their members.
1. Private Access Modifier : The private modifier restricts access to members within their enclosing class. 
    It is commonly used to protect fields and internal implementation details.
2. Default Access Modifier (Package-Private) : When no access modifier is specified, a class or member has package-private access. 
   It can be accessed by other classes within the same package.
3. Protected Access Modifier : The protected modifier allows access within the same package and from subclasses in other packages, 
   subject to Java's protected-access rules.
4. Public Access Modifier : The public modifier provides the widest accessibility. Public members can be accessed from other
   classes wherever their declaring type is accessible.



