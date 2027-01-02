Generics : Generics allow us to write classes, interfaces, and methods that can work with different data types while maintaining type safety.
Provide compile-time type safety by preventing incompatible type assignments.
Improve code reusability and eliminate unnecessary explicit type casting.

1. Generic class : A generic class in Java is a class that uses type parameters to work with different data types while maintaining
   compile-time type safety. It allows the same class implementation to be reused with different reference types.
   Supports single or multiple type parameters.
   Eliminates the need for explicit type casting when retrieving values.
   Syntax :
   class ClassName<T> {
   T variable;
   T methodName(){
   return variable;
   }
   }
   T represents a type parameter declared inside angle brackets.
   The type parameter can be used for fields, method parameters, and return types.
   The actual type argument is specified when declaring or creating an object.
   Generic Class with Single Type Parameter : A generic class with a single type parameter can operate on one specified type for each parameterized instance.
   Generic Class with Multiple Type Parameters : A generic class can declare multiple type parameters separated by commas.
   This is useful when a class needs to store or process different types together, such as key-value pairs.
   Java generics support reference types, not primitive types. Use wrapper classes such as Integer, Double, and Character instead.

Box<int> box = new Box<>();      // Invalid
Box<Integer> box = new Box<>();  // Valid

2. Generic Interface : A generic interface declares type parameters that allow its implementing classes to work with different types.
   A generic interface declares one or more type parameters that can be used in its method declarations.
   An implementing class can provide a specific type argument or declare its own type parameters.
   Supports abstract, default, static, and private methods, along with constants.
   Allows type restrictions using bounded type parameters.

3. Generic Methods : A Generic Method is a method that declares its own type parameter and can work with different data types.
   Generic methods are methods that introduce their own type parameters. This is similar to declaring a generic type, but the
   type parameter's scope is limited to the method where it is declared. Static and non-static generic methods are allowed,
   as well as generic class constructors.
   The important thing to understand is that a generic method can be created inside:
- A normal (non-generic) class.
- A generic class.
- A static method.
- A non-static method.
  public <T> void print(T value)
  Part	      Meaning
  public	 Access modifier
  <T>	     Declares a type parameter
  void	     Return type
  print	     Method name
  T value	Parameter whose type is T   
  To return a value from a generic method, you declare a type parameter (commonly <T>) and use that same type as the method's return type.
  You can also create a generic method inside a generic class.
  A static method can also be generic.
  A static method cannot directly use a class-level generic type parameter because static members belong to the class,
  not to a particular parameterized object.

4. Multiple Type Parameters : Multiple type parameters allow us to declare more than one generic type parameter in a class, interface, or method.

Bounded Type Parameters : Bounded type parameters in Java generics restrict the types that can be used as type arguments.
They are useful when generic code needs to operate on a specific type or its subtypes.

Allow access to methods defined by the upper bound without explicit type casting.
Prevent incompatible type arguments at compile time.

Bounded type parameters don't just restrict data types.
They also allow us to access the methods available in the specified bound.

We want to create a generic method that accepts only numeric types such as:
- Integer
- Double
- Float
- Long
  But we don't want it to accept:
- String
- Boolean
- Employee
- Any unrelated object type
  We use Bounded Type Parameters.

Upper bound :

syntax : <T extends Type>
T represents the type parameter.
extends specifies the upper bound, whether it is a class or an interface.
Type represents the permitted type and its subtypes.

Multiple Bounds : Multiple bounds allow a type parameter to satisfy more than one type constraint.
The bounds are separated using the & symbol.

A type parameter can have at most one class bound, which must appear first.
A class bound is optional; multiple bounds can consist entirely of interfaces.
The type argument must satisfy all specified bounds.

syntax :
// Using a class and interfaces
<T extends ClassName & Interface1 & Interface2>

// Using only interfaces
<T extends Interface1 & Interface2>
At most one class bound: Java only supports single inheritance for classes, so a type argument can't inherit from two 
different concrete/abstract classes.
Class bound must appear first: This matches Java's class declaration syntax (class Sub extends Super implements Interface1, 
Interface2) and simplifies type erasure—the compiler erases the type parameter to its first (leftmost) bound.
All bounds must be satisfied: Any type argument passed in must extend the specified class (if present) and implement 
every listed interface, allowing the generic class or method to safely call methods from all of them on instances of T.
