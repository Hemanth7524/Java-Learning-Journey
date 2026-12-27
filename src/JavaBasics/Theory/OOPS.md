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











