OOP Concepts in Java : Object-Oriented Programming (OOP) is a programming paradigm based on the concept of objects that contain 
data (fields) and behavior (methods). It focuses on designing software that closely represents real-world entities. It is used to:
Object-Oriented Programming is a methodology or paradigm to design a program using classes and objects. 
It simplifies software development and maintenance by providing some concepts.

Improves code reusability
Enhances maintainability and scalability
Makes programs easier to understand and manage  

Problems OOP helps address
1. Code duplication: Reuse common code through inheritance and composition.
2. Difficult maintenance: Organize code into manageable classes.
3. Data security: Control access to internal data through encapsulation.
4. Complexity: Hide unnecessary implementation details through abstraction.
5. Extensibility: Add new functionality using inheritance, interfaces, and polymorphism.

An object represents something that has:
- State: The data or properties of an object.
- Behavior: The actions an object can perform.

Characteristics of OOP : 
classes and objects : Classes and objects are fundamental concepts of Object-Oriented Programming (OOP) in Java. 
They help organize data and methods into reusable structures.

A class defines the properties and behavior of objects.
An object is an instance of a class with its own state and identity.
Multiple objects can be created from the same class.

1. class : A class is a blueprint for creating objects. It defines fields to store data and methods to perform operations.

    A class does not take any byte of memory.
    A class is just like a real-world entity, but it is not a real-world entity. It's a blueprint where we specify the functionalities.
    A class contains mainly two things: Methods and Data Members.
    A class can also be a nested class.
    Classes follow all of the rules of OOPs such as inheritance, encapsulation, abstraction, etc.
    A class can contain fields, methods, constructors, and nested types.
    Objects created from the same class share its defined structure.
    
    Syntax: class Student {
                // Fields
                // Constructors
                // Methods
            }
    
      - class is a Java keyword.
      - Student is the class name.
      - Curly braces define the class body.
    
    Java Class Attributes : Java class attributes are the variables that are bound in a class i.e., the variables which are used 
    to define a class are class attributes.
    A class attribute defines the state of the class during program execution. A class attribute is accessible within class 
    methods by default.
    Syntax : access_modifier type attribute_name;
    Accessing Java Class Attributes : object_name.attribute_name;
    Modifying Java Class Attributes : object_name.attribute_name  = new_value;
    Making Java Class Attributes Read Only : 
    You can also make the class attributes read-only by using the final keyword after the access modifier while declaring an attribute.
    Syntax : access_modifier final data_type attribute_name;
    
    Java Class Methods : The class methods are methods that are declared within a class. 
    They perform specific operations and can access, modify the class attributes.
    Class methods declaration is similar to the user-defined methods declaration except that class methods are declared within a class.
    The class methods are declared by specifying the access modifier followed by the return type, method_name, and parameters list.
    syntax : modifier returnType nameOfMethod(Parameter List) {
                // method body
             }
    modifier − It defines the access type of the method and it is optional to use.
    returnType − The returns data type of the class method.
    nameOfMethod − This is the method name. The method signature consists of the method name and the parameter list.
    Parameter List − The list of parameters, it is the type, order, and number of parameters of a method. 
    These are optional, method may contain zero parameters.
    method body − The method body defines what the method does with the statements.
    
    Accessing Java Class Methods : object_name.method_name([parameters]);


2. Objects : An object is an instance of a class created during program execution. It has three main characteristics:

    State refers to the values stored in an object's instance fields.
    Behavior refers to the operations performed through its methods.
    Identity distinguishes an object from other objects, even when they have the same field values.
    
    Object Declaration and Instantiation
    Object creation involves declaring a reference variable, creating an object, and assigning its reference.
    
    Declaration/Instantiation and Initialization
    This declares a reference variable named tuffy. No Dog object is created at this stage. The local variable must be assigned before use.
    
    Dog tuffy;  //Declaration Dog is the reference type. and tuffy is reference variable
    
    The new keyword creates an object, invokes its constructor, and returns a reference to it.
    
    tuffy = new Dog("Tuffy", 5);  //Instantiation and Initialization
    
      - new is a Java keyword used to create an object.
      - Dog() invokes a constructor.
      - The constructor participates in initializing the newly created object.
    
    Ways to Create Objects :
    1: Using new Keyword (Most Common)
    Using the new keyword is the most basic and easiest way to create an object in Java. Almost 99% of objects are created in this way. 
    new keyword allows us to call any constructor, whether it's a default or parameterized one.
    2: Using clone() Method
    The clone() method creates a shallow copy of the object. It does not invoke any constructor. 
    The class must implement the Cloneable interface and override the clone() method.
    3: Using Deserialization
    When an object is deserialized, Java creates a new object without calling the constructor. 
    The class must implement the Serializable interface.
    4: Using Constructor.newInstance() from Reflection API
    Constructor.newInstance() method is part of Java's Reflection API and can be used to invoke private constructors, 
    parameterized constructors, or even bypass normal object instantiation flow.
    5: Class.forName().newInstance()
    This method is deprecated in Java 9 because it throws checked exceptions awkwardly and only works with no-arg public constructors
    
3. Constructors : A constructor is a special class member used to initialize an object when it is created. 
    It has the same name as the class in which it is declared.
    Constructors do not have a return type, not even void.
    Constructors are invoked automatically during object creation using the new keyword.
    A class can have multiple constructors with different parameter lists.
    Syntax: accessModifier ClassName(parameters) {
               // Constructor body
            }
    Note : The access modifier and parameters are optional.
    Characteristics : 
    Constructor name must be the same as the class name
    Constructors do not have a return type
    Constructors are invoked during object creation
    Constructors cannot be inherited : A child class does not inherit its parent's constructors as ordinary inherited members.
                                       However, a child constructor can invoke a parent constructor using super().
    Constructors can be overloaded
    Constructors cannot be overridden

    Types of Constructors : 
    1: Default Constructor : A default constructor is a no-argument constructor automatically provided by the compiler 
        when a class does not explicitly declare any constructor.
        A default constructor is compiler-generated, whereas a no-argument constructor can also be explicitly defined by a programmer. 
        Note : The compiler provides a default constructor only when you don't declare any constructor.
    2: No-Argument Constructor : As the name specifies, the No-argument constructor does not accept any argument. 
        By using the No-Args constructor you can initialize the class data members and perform various activities that you 
        want on object creation.
        Unlike the default constructor, a no-argument constructor can be written explicitly by the programmer.
    3: Parameterized Constructor : A parameterized constructor is a constructor that accepts parameters to initialize an object's instance variables.
        A parameterized constructor accepts one or more parameters to initialize an object with specific values.  
    4: Copy Constructor in Java : A Copy Constructor in Java is a constructor that creates a new object by copying the values 
        of an existing object of the same class. Unlike C++, Java does not provide a default copy constructor, so it must be 
        explicitly defined by the programmer.
        Helps create independent copies of objects.
        Can be used for shallow or deep copying.
        Improves code readability and object management.
        Syntax : class ClassName {  
                    ClassName(ClassName obj) {     
                        // Copy data members  
                    }
                 }
        Steps to Implement a Copy Constructor : 
        Create a class.
        Define instance variables.
        Create a parameterized constructor.
        Create a constructor that accepts an object of the same class.
        Copy the values of the object into the current object.
        Use the copied object whenever a duplicate object is required.
        For object references, perform deep copying if complete independence is
    5: Private Constructor : A private constructor restricts access to object creation outside the declaring class. 
        It is commonly used in utility classes and the Singleton design pattern.
        A private constructor is a constructor declared using the private access modifier.
        It prevents other classes from creating objects of that class using the new keyword.
    - Constructor Overloading : Constructor overloading means defining multiple constructors within the same class with different 
        parameter lists.
        The parameter lists must differ in their number, types, or order of parameters.
    
4. this Keyword : The this keyword is a reference that refers to the current object whose constructor or instance method is 
    executing. It is mainly used to distinguish instance variables from local variables or parameters with the same name.
    Allows access to instance members and supports passing or returning the current object.
    Supports constructor chaining using this().
    Cannot be used in a static context.
    Important: this does not create a new object. It simply refers to the object that is currently executing the code.
    - Using this to refer to instance variables
    - Using this to call current class methods. Invoke an Instance methods
    - Using this() to call another constructor. We use this() to call another constructor in the same class.
      It helps us avoid writing the same initialization code in multiple constructors.
      For example, if several constructors need to initialize common fields, one constructor can call another constructor 
      to perform that initialization.
    - Passing the current object as an argument to both methods and constructors.
    - Returning the current object using this. We can also return this from a method. It returns the current object.
    - Important rules of this
      1. this refers to the current object.
      2. It can be used in instance methods and constructors.
      3. It cannot be used directly inside a static method because static methods belong to the class, not to a particular object.
      4. this() calls another constructor in the same class.
      5. You cannot use both this() and super() to call constructors in the same constructor.
      6. this does not create a new object.


https://chatgpt.com/c/6b2e0a6b-bcd8-83ee-b9d7-811c00b62135

5. Constructor Chaining : Constructor chaining is the process of calling one constructor from another constructor within the same 
    class or from a parent class. It helps reduce code duplication and improves code readability by reusing existing constructor 
    logic. Constructor chaining is achieved using the this() and super() keywords.
    Uses this() for constructors within the same class.
    Uses super() to call a parent class constructor.
    Types of Constructor Chaining : 
    1. Constructor Chaining Within the Same Class Using this() : Constructor chaining within the same class occurs when one 
        constructor calls another constructor of the same class using the this() keyword. It is mainly used to reuse 
        initialization code between multiple constructors.
        this() calls another constructor of the same class.
        It must be written as the first statement in a constructor.
        Rules of constructor chaining :
        The this() expression should always be the first line of the constructor.
        There should be at-least be one constructor without the this() keyword (constructor 3 in above example).
        Constructor chaining can be achieved in any order.
    2. Constructor Chaining Using super() (Parent Class) : Constructor chaining between classes occurs when a child class 
        constructor calls the parent class constructor using the super() keyword. It ensures that the parent class object is 
        initialized before the child class object.
        It must be the first statement in the child class constructor.
        Used in inheritance to initialize superclass members.
        Syntax : class Parent {
                     Parent() {
                         // parent constructor
                     }
                  } 
                  class Child extends Parent {
                      Child() {
                          super();
                          // child constructor
                      }
                  }
        Note : Similar to constructor chaining in same class, super() should be the first line of the constructor as super 
        class's constructor are invoked before the sub class's constructor.

        Constructor Chaining Using Initialization Block : An initialization block is a block of code that executes before 
        constructors whenever an object is created. It is useful when the same code needs to run for multiple constructors.
        Used to initialize common resources.
        Multiple initialization blocks execute in the order they are defined.
    
        syntax :     // block to be executed before any constructor.
                    {
                        System.out.println("init block");
                    }

        NOTE: If there are more than one blocks, they are executed in the order in which they are defined within the same class

6. Static Keyword : The static keyword is used to declare class-level variables, methods, initialization blocks, and nested 
    classes. Static members belong to the class rather than individual objects.
    Static variables share a single value across all instances of a class. 
    Static methods can be called using the class name without creating an object.
    Static blocks initialize class-level data when the class is initialized.
    the static keyword is used to declare members that belong to the class rather than individual objects.
    Types of Static Members : four main components.
    1. Static Variables : A static variable in Java is a class-level variable that is declared using the static keyword. 
        Unlike instance variables, only one copy of a static variable is created and shared among all objects of the class, 
        making it useful for storing common data.
        Declared using the static keyword and belongs to the class rather than individual objects.
        A single copy of the variable is shared by all instances of the class.
        Commonly used for constants, configuration values, counters, and data shared across all objects.
        Normally, when we create an object, each object gets its own copy of instance variables.
        But when we declare a variable as static, there is one shared class variable for that class (within a particular class loader).
        We are accessing the static variable using the class name.
        If we change a static variable all the objects will updated with the changed value because the variable is shared.
        - Instance variable → object-specific data.
        - Static variable → class-level shared data.
        syntax : class ClassName {
                    static dataType variableName;
                 }
        Static variables are useful when the same value needs to be shared among all objects of a class.
        Maintaining shared application state.
        Important points : 
        Sharing common information among all instances.
        Static variables can only be declared at the class level (not inside methods).
        They are initialized when the class is loaded into memory.
        All objects share the same copy of a static variable.
        Static variables can be accessed using the class name without creating an object.
        If one object modifies a static variable, the updated value becomes visible to every other object.
    2. Static Methods : In Java, the static keyword is used to create methods that belongs to the class rather than any specific 
        instance of the class. Any method that uses the static keyword is referred to as a static method.
        A static method in Java is associated with the class, not with any object or instance.
        It can be accessed by all instances of the class, but it does not rely on any specific instance.
        Static methods can access static variables directly without the need for an object.
        They cannot access non-static variables (instance) or methods directly.
        Static methods can be accessed directly in both static and non-static contexts.
        We are calling the static method using the class name.
        Syntax : access_modifier static return_type methodName() {
                     // method body
                  }
        Syntax to Call a Static Method : ClassName.methodName();
        - The JVM executes the static method first, even before creating class objects. So, static methods cannot access 
           instance variables, as no object exists at that point.
        - Static methods cannot directly access instance members
        - A static method access an instance variable by creating or receiving an object reference.
        - An instance method can access both instance and static members.
        - Cannot use this because it belongs to class not an individual object.
        To access or modify static variables or perform actions not tied to any instance.
        Useful for utility or helper classes like Collections, Math, etc.
        Non-static data members or non-static methods cannot be used by static methods, 
        and static methods cannot call non-static methods directly.
        In a static environment, this and super are not allowed to be used.
        main Method Static in Java : The main method must be static because the JVM does not create an object of the class before 
        invoking it. If it were a non-static method, JVM would first build an object before calling the main() method, 
        resulting in an extra memory allocation difficulty.
    3. Static block : Whenever we use a static keyword and associate it to a block, then that block is referred to as a static 
        block. Java supports static block (also called static clause) that can be used for static initialization of a class. 
        This code inside the static block is executed only once: the first time the class is loaded into memory.
        Calling of static block in Java : In order to call any static block, there is no specified way, as a static block 
        executes automatically when the class is loaded in memory.
        It is mainly used to initialize static variables or perform class-level initialization.
        Syntax : static { // lines of code }
        Java executes a class's static initialization when that class is initialized, before its static members are used for the 
        first time.
        When you run a Java program, the JVM loads and initializes the required classes.
        For a class being initialized:
        - Static variables receive their default values.
        - Static field initializers and static blocks execute in their textual order.
        - The class initialization completes.
        - The relevant static method can execute.
        Static blocks can also be executed before constructors.
    4. Static Nested Classes : A static nested class is declared inside another class using the static keyword. 
        Unlike a non-static inner class, it does not require an instance of the enclosing class.
        A static nested class is not a shared object. It is a nested type that can have multiple independent instances.

    static final variabl (constant): static means it belongs to the class. final means it cannot be reassigned after initialization.

7. Encapsulation : Encapsulation in Java is an Object-Oriented Programming concept that combines data and related methods into 
    a single class. It helps control how an object's internal state is accessed and modified.
    Prevents unwanted direct access to internal data.
    Allows data to be accessed or updated through defined methods.
    Encapsulation is one of the four fundamental pillars of Object-Oriented Programming (OOP).
    Encapsulation is the process of wrapping data (variables) and the methods that operate on that data into a single unit (class), 
    while controlling access to that data.
    Encapsulation is commonly implemented using the following steps:
    1. private access modifier
    2. Getter and setter methods
    Declare instance variables as private to restrict direct access from outside the class.
    Provide getter and setter methods when external access or modification is required.
    Add validation inside methods to ensure that only acceptable values are assigned.
    Reduces dependencies on the internal implementation of a class.
    Allows internal changes without affecting code that uses the class's public interface.
    Makes debugging and maintenance easier by keeping data-related operations within the class.
    Limitations of Encapsulation
    Additional methods may increase code length.
    Poorly designed getters and setters can expose internal state unnecessarily.
    Requires careful design to determine which operations should be accessible.
    When you use an ATM:
    - You enter your PIN.
    - You request a withdrawal.
    - You receive money if the transaction is valid.
    But you cannot directly access the internal cash storage or modify the bank's account balance.
    The ATM controls how you interact with the internal system.
    Similarly, in Java, encapsulation protects an object's data and allows access through controlled methods.
    Data integrity means maintaining the correctness and validity of data.
    Getter methods : A getter is a method used to retrieve the value of a private variable.
    Setter methods : A setter is a method used to modify the value of a private variable.
    Encapsulation does not mean that every private variable must have both a getter and a setter.
    We can control access depending on our requirements.
    Access                       provided	Meaning
    Getter and setter	         Read and modify through controlled methods.
    Getter only	                 Read-only through the public API.
    Setter only	                 Write-only through the public API.
    Neither	                     No direct external access through those methods.
    - Data hiding focuses on restricting access. Restricting direct access to an object's internal data.
    - Encapsulation focuses on bundling data and behavior together and controlling access.

8. Abstraction : Abstraction is an Object-Oriented Programming (OOP) concept that hides implementation details and exposes only 
    essential functionality. It focuses on what an object does rather than how it performs an operation.
    Reduces complexity by hiding unnecessary implementation details.
    Improves code flexibility by allowing different implementations of common functionality.
    - Hiding implementation details: The user doesn't need to know how something works internally.
    - Showing essential functionality: The user only needs to know what operation is available and how to use it.
    Ex : The ATM exposes the operations you need while hiding the internal implementation.
    Key idea : You know what an operation does and how to use it, without needing to know all the internal details of how it is implemented.
    Ways to Achieve Abstraction
    1. Abstract Class : An abstract class is a class declared using the abstract keyword that cannot be instantiated directly. 
        It provides a common structure for related classes and can contain abstract methods, concrete methods, or both.
        It can contain constructors, instance variables, static methods, and final methods.
        Subclasses can extend an abstract class and implement its abstract methods.
        syntax : abstract class ClassName{
                     // Abstract method
                     abstract void methodName();
                     // Concrete method
                     void display(){
                         System.out.println("Method implementation");
                     }
                 }
        Properties of Abstract Class :
        Cannot Be Instantiated : An abstract class cannot be instantiated directly. However, its reference can hold an object of a concrete subclass.
        Can Have a Constructor : An abstract class can have a constructor, which executes when an object of its subclass is created.
        Can Have No Abstract Methods : A class can be declared abstract even if it contains only concrete methods.
        Can Contain Final and Static Methods : An abstract class can contain final and static methods. 
        - Final methods can be inherited but cannot be overridden.
        - Static methods belong to the class and can be called using its name.
        A Class Containing an Abstract Method Must Be Abstract : If a class contains at least one abstract method, it must be 
         declared using the abstract keyword.
        A Subclass Can Also Be Abstract : If a subclass does not implement all inherited abstract methods, it must also be 
         declared abstract. A concrete subclass must implement all remaining abstract methods.
        Abstract class can contain:
        - Abstract methods
        - Normal (concrete) methods
        - Instance variables
        - Static variables
        - Constructors
        - Static methods
        - final methods
        abstract method : An abstract method is a method that has a declaration but does not have an implementation (method body).
        An abstract method in Java is a method that is declared without a body and is marked using the abstract keyword. 
        It specifies what a method should do but leaves the implementation to subclasses. Abstract methods are used to achieve 
        abstraction by defining a common contract that derived classes must follow.
        Must be implemented by subclasses.
        Helps achieve abstraction in Java.
        Supports runtime polymorphism.
        Syntax : abstract returnType methodName(parameterList);
        abstract + returnType: Defines a method with no body and specifies what type of value it will return (e.g., int, void, String)
        methodName: The name used to identify and call the method
        parameterList: Inputs given to the method inside () (can be empty, single, or multiple values)
        One more important rule : An abstract method cannot be declared private, static, or final.
          - private methods cannot be overridden by subclasses.
          - static methods belong to the class and are not overridden as instance methods.
          - final methods cannot be overridden.

    2. Interface : An interface in Java is a reference type that defines a contract containing methods and constants that implementing classes can use. 
        It helps achieve abstraction and allows different classes to provide their own implementations of common behavior.
        An interface defines what functionality a class should provide, while the implementing class provides the actual implementation.
        Defines common behavior without specifying its complete implementation.
        Allows a class to implement multiple interfaces.
        It specifies methods that a class must implement, subject to the rules of the interface.
        Consider a payment system that supports UPI and card payments. Both payment methods perform the same operation,
         but their implementations are different.
        interface Vehicle {
            void start();
        }
        Here:
        - interface → Keyword used to declare an interface.
        - Vehicle → Interface name.
        - void start(); → Abstract method declaration. is equivalent to public abstract void start();
        In an interface, an ordinary method declaration without a body is implicitly public abstract.
        we cannot directly create an object of an interface 
        we can create an interface reference that points to an object of an implementing class.
        one interface have multiple implementations
        Rules : 
        Interface variables are constants : Variables declared inside an interface are implicitly:
          Interfaces contain only static and final variables
          You cannot change its value after initialization.
          - public
          - static
          - final
        Interfaces can have multiple types of methods
          - Abstract methods : Methods without a body.
          - Default methods : Methods with an implementation using the default keyword. An implementing class inherits this default implementation and can override it if required.
            A default method is a method declared using the default keyword that contains an implementation.
            Can be inherited by implementing classes.
            Can be overridden by implementing classes.
          - Static methods : Methods that belong to the interface itself.
          - Private methods : Private methods can be used inside the interface to share common implementation code between its default and static methods.
        A class can implement multiple interfaces (Multiple inheritance): This is a particularly important feature.
        
        Relationship Between Class and Interface
        A class can extend another class and implement an interface, while an interface can only extend another interface, not implement a class.
        Java supports the following relationships between classes and interfaces:
         A class can extend only one class.
         A class can implement multiple interfaces.
         An interface can extend one or more interfaces.
         An interface cannot implement a class or another interface.
       
9. Inheritance : Inheritance in Java is an object-oriented programming (OOP) concept that allows a class to acquire accessible 
    fields and methods from another class. It establishes a relationship between a superclass and a subclass.
    Promotes code reusability by sharing common functionality across classes.
    Allows subclasses to introduce new functionality or override inherited methods.
    Inheritance is an OOP concept in which one class acquires the properties and behaviours of another class.
    A child class can reuse the variables and methods of a parent class without writing them again.
    Syntax : class Parent{
                 // Fields and methods
             }
             class Child extends Parent{
                 // Additional fields and methods
             }
    Superclass: The class from which members are inherited.
    Subclass: The class that inherits members from another class.
    extends: Keyword used to inherit a class.
    implements: Keyword used by a class to implement interfaces.
    super: Keyword used to access superclass members or invoke its constructor.
    Types of Inheritance : Java supports single, multilevel and hierarchical inheritance through classes. 
     Multiple and hybrid inheritance structures can be achieved using interfaces.
    1. Single Inheritance : A subclass inherits accessible members from a single superclass.
    2. Multilevel Inheritance : A class inherits from another subclass, forming a chain of inheritance.
    3. Hierarchical Inheritance : Multiple subclasses inherit from the same superclass.
    4. Multiple Inheritance Through Interfaces : Java does not support multiple inheritance. 
       However, a class can implement multiple interfaces and inherit their default methods.
       If two of the parent classes have a method with the same signature, the compiler cannot determine which one to execute.
       This ambiguity is the reason Java does not support multiple inheritance with classes Diamond Problem.
    5. Hybrid Inheritance : Hybrid inheritance combines two or more inheritance patterns. Java supports such structures 
       through a combination of class inheritance and interface implementation.
    IS-A type of Relationship : The IS-A relationship represents inheritance between types. For example, a dog is an animal, and a puppy is a dog.
    Access inherited fields and methods according to their access modifiers.
    Declare additional fields and methods.
    Override inherited instance methods that permit overriding.
    Hide accessible superclass fields and static methods.
    Invoke superclass constructors using super().

10. Polymorphism : Polymorphism is one of the fundamental concepts of Object-Oriented Programming (OOP) that allows a single 
    entity to take multiple forms. It enables the same method or interface to behave differently depending on the object involved. 
    Polymorphism improves code flexibility, reusability, and maintainability.
    Polymorphism means "many forms".
    It allows the same method to exhibit different behaviors.
    It is achieved through method overloading and method overriding.
    Example: Consider a person who plays different roles in life, like a father, a husband, and an employee. 
    Each of these roles defines different behaviors of the person depending on the object calling it. 
    Types of Polymorphism : 
    1. Compile-time Polymorphism Method Overloading : Compile-time polymorphism also known as static polymorphism or early binding, 
       is a type of polymorphism where the method call is resolved by the compiler during compilation. It allows multiple methods to have the same name but different parameter lists.
       Achieved using method overloading.
       Improves code readability and reusability.
       Provides faster execution compared to runtime polymorphism.
       Compile-time polymorphism also known as static polymorphism, occurs when 
       the method to be executed is determined during compilation. It is primarily achieved through method overloading.
       Method selection occurs at compile time.
       Improves readability and flexibility.
       Method overloading means defining multiple methods with the same name but different parameter lists within the same class.
       Method overloading allows multiple methods with the same name but different parameter lists within the same class. 
       The compiler chooses the appropriate method based on the arguments passed. The parameters can differ in:
       - Number of parameters.
       - Types of parameters.
       - Order of parameter types.
       syntax : class Demo {
                    void show(int a) {
                    }
                    void show(int a, int b) {
                    }
                }
       Rules : 
       - Changing the return type alone is not method overloading : Both methods have exactly the same name and parameter list.
         Only their return types are different. Java cannot distinguish between these methods using the return type alone.
       - Changing parameter count is valid.
       - Changing parameter types is valid.
       - Changing parameter order is valid.
       - we can overload static methods
       - we can overload constructors
    2. Runtime Polymorphism Method Overriding : Dynamic Method Dispatch is the mechanism by which a call to an overridden method 
        is resolved at runtime rather than at compile time. It enables Java to support runtime polymorphism, where a superclass 
        reference can refer to a subclass object, and the method that gets executed depends on the actual object type.
        Supports late binding (dynamic binding).
        Enables one interface to represent multiple implementations.
        Widely used in frameworks and API design for generic programming
        Dynamic Method Dispatch : A Parent reference is pointing to a Child object.
        synatax : Parent obj = new Child();
                 obj.method();
        Parent = reference type 
        Child = actual object type
        Upcasting in Java : if a superclass contains a method that is overridden by a subclass, then when different types of objects are referred to through a superclass reference variable, different versions of the method are executed.
        Method overriding in Java allows a subclass to provide a specific implementation of a method that is already defined in its 
        parent class. It is one of the key features of runtime polymorphism in object-oriented programming.
        Access modifier cannot be more restrictive than the parent method
        Achieved when child and parent classes have methods with the same signature
        Static, final, and private methods cannot be overridden
        Rules for Method Overriding
        Name, parameters, and return type must match the parent method.
        Java picks which method to run at run time, based on the actual object type, not just the reference variable type.
        Static methods cannot be overridden.
        The @Override annotation catches mistakes like typos in method names.
        - Calling Parent Method Using super
        - Final Methods Cannot Be Overridden
        - Static Methods
          Static methods cannot be overridden; defining a static method in a subclass with the same signature as in the superclass hides the superclass method.
          Instance methods can be overridden, but a subclass cannot override a superclass static method.
          A static method in a subclass with the same signature as a superclass static method hides the original method.
        - Private Methods
          Private methods cannot be overridden because they are not visible to subclasses.
          A subclass method with the same name is treated as a new, independent method, unrelated to the parent class.
        The reference type determines which members you can access at compile time. For overridden instance methods, 
        the actual object's implementation determines what executes at runtime.

11. Super Keyword : The super keyword in Java is used within a subclass to access members of its superclass. It also allows 
    a subclass constructor to invoke its immediate superclass constructor.
    Accesses superclass variables and overridden methods. 
    Supports constructor chaining between parent and child classes.
    1. Use of super with Variables : When a subclass declares a variable with the same name as a superclass variable, the 
        superclass variable is hidden. The super keyword provides access to the hidden variable.
    2. Use of super with Methods : When a subclass overrides a superclass method, the super keyword can invoke the superclass implementation.
    3. Use of super with Constructors : The super() statement invokes the immediate superclass constructor. 
        It can call both no-argument and parameterized constructors.

https://chatgpt.com/c/6b2f2b8f-6e18-83ee-98a1-4fc93667c6bd

12. Object Class : The Object class is the root of the Java class hierarchy and belongs to the java.lang package. 
    Every Java class, except Object itself, directly or indirectly inherits from it.
    Provides common methods for object comparison, representation, copying, and thread coordination.
    Allows objects of different classes to be accessed through a common reference type.
    The Object class is declared in the java.lang package and does not need to be explicitly imported.
    public class Object
    When a class does not explicitly extend another class, it implicitly extends Object.
    class Student{
        // Implicitly extends Object
    }
    Object Class Methods : The Object class provides methods for accessing object information, defining equality, 
     creating copies, and coordinating threads.
    Object is the root class of all Java classes.
    Every class inherits from the Object class either directly or indirectly.
    If a class does not explicitly extend another class, it automatically extends Object.
    Classes that extend other classes also inherit Object through the inheritance chain.
    Therefore, methods like toString(), equals(), hashCode(), and getClass() are available to every Java object.
    1. toString() Method : The toString() method of the Object class returns the string representation of an object. 
        Since every Java class directly or indirectly inherits from the Object class, all classes automatically have access to this method.
        Defined in the java.lang.Object class.
        Can be overridden to display meaningful object information.
        Widely used for debugging, logging, and displaying object details.
    2. getClass() Method : The getClass() method returns a Class object representing the runtime class of an object.
    3. equals() and hashCode() : In java equals() method is used to compare equality of two Objects. 
       The equality can be compared in two ways:
       Shallow comparison: The default implementation of equals method is defined in Java.lang.Object class which simply checks 
       if two Object references (say x and y) refer to the same Object. i.e. It checks if x == y. 
       Since Object class has no data members that define its state, it is also known as shallow comparison.
       Deep Comparison: Suppose a class provides its own implementation of equals() method in order to compare the Objects of 
       that class w.r.t state of the Objects. That means data members (i.e. fields) of Objects are to be compared with one 
       another. Such Comparison based on data members is known as deep comparison.
        syntax : public boolean equals  (Object obj)
       // This method checks if some other Object
       // passed to it as an argument is equal to
       // the Object on which it is invoked.
       Reflexive : for any reference value a, a.equals(a) should return true.
       Symmetric : for any reference values a and b, if a.equals(b) should return true then b.equals(a) must return true.
       Transitive : for any reference values a, b, and c, if a.equals(b) returns true and b.equals(c) returns true, 
          then a.equals(c) should return true.
       Consistent : for any reference values a and b, multiple invocations of a.equals(b) consistently return true or 
          consistently return false, provided no information used in equals comparisons on the object is modified.
       hashCode() method
       It returns the hashcode value as an Integer. Hashcode value is mostly used in hashing based collections like HashMap, 
       HashSet, HashTable....etc. This method must be overridden in every class which overrides equals() method. Syntax :
       public int hashCode()
       // This method returns the hash code value 
       // for the object on which this method is invoked.
    4. clone() : Object cloning in Java is the process of creating an exact copy of an existing object. The clone() method, 
       defined in the Object class, is used to perform cloning and create a new object with the same state as the original object.
       Reduces manual effort compared to copy constructors.
       Throws CloneNotSupportedException if cloning is not supported.
       Helps duplicate object state efficiently.
       Syntax : class MyClass implements Cloneable {
                   @Override
                   public Object clone() throws CloneNotSupportedException {
                       return super.clone();
                   }
                }
    5. wait() , notify(), notifyAll() and finalize()

13. final Keyword : The final keyword in Java is a non-access modifier used to define constraints on variables, methods, and 
    classes. It helps developers express design intent and maintain predictable program behavior.
    A final reference can refer to a mutable object whose state may still change.
    A final variable can be initialized later if it satisfies Java’s definite-assignment rules.

    1. Final Variable : A variable declared with the final keyword cannot be reassigned after it has been initialized.
    syntax : final dataType variableName = value;
       Type                                        Description
    Initialized final variable                 Assigned during declaration.
    Blank final variable                       Declared without an initial value and assigned later.
    Static final variable                      Belongs to the class and can be assigned only once.
    Static blank final variable                Initialized during class initialization, typically in a static block.
    2. Final Reference Variables : When a reference variable is declared final, it cannot refer to another object after assignment. 
    However, the referenced object's internal state may still change.
    3. Final Method : A final method can be inherited and called by a subclass, but the subclass cannot override it.
    4. Final Class : A final class cannot be extended by another class. It is useful when inheritance should not be allowed.




