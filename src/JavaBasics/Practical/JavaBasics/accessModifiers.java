package JavaBasics.Practical.JavaBasics;


class MathUtils{

    // private field
    // The name field cannot be accessed directly from the accessModifiers class because it is private.
    // The public getter and setter methods provide access to the field.
    private String name;

    // The pi variable has package-private access. Since MathUtils and accessModifiers belong to the same package, accessModifiers can access it directly.
    // default is not an access modifier keyword. Package-private access is applied when no access modifier is specified.
    double pi;

    // maths extends MathUtils and accesses the inherited protected field value through its own method,
    // even though the classes belong to different packages.
    protected int value;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    // The add() method is declared public, allowing the Geeks class to access it through MathUtils.
    // Public accessibility depends on the visibility of the declaring type and Java module access rules,
    // including package exports. Top-level classes and interfaces can be declared public or package-private, but not
    // private or protected.
    public static int add(int a, int b){
        return a + b;
    }
}

class maths extends MathUtils{

    // A subclass in another package can access an inherited protected instance member through this, super, or a qualifying
    // reference whose type is the accessing subclass or one of its subclasses. It cannot access that member through an
    // arbitrary superclass reference. Top-level classes cannot be declared protected.
    public void setValue() {
        value = 1000;
    }


    public int getValue() {
        return value;
    }
}

public class accessModifiers  {
    public static void main(String args[]) {
        MathUtils obj = new MathUtils();
        obj.setName("Maths");
        System.out.println(obj.getName());
        // System.out.println(obj.name);        // error trying to access private variable

        obj.pi = 3.14;                          // default variable accessing
        System.out.println(obj.pi);

        maths obj1 = new maths();
        obj1.setValue();
        System.out.println(obj1.getValue());     // accessing the protected field

        System.out.println(MathUtils.add(1,1)); // accessing the public method
     }
 }
