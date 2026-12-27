package JavaBasics.Practical.OOPS;


class Student2 {

    String name;
    int age;
    int marks;

    Student2(String name,int age,int marks) {

        this(marks); // using this() to call another constructor in the same class. This is known as constructor chaining using this()

        // Inside the constructor, we have two variables with the same name:
        // - String name; — the instance variable belonging to the object.
        // - Student(String name) — the constructor parameter

        // Java treats both references as the constructor parameter because the parameter name hides (shadows) the
        // instance variable.
        // So, we are assigning the parameter to itself. The object's instance variable remains unchanged and retains
        // its default value, null.

        // Using this to refer to instance variables
        this.age = age;  //  - this.age → instance variable of the current object.
                         //   - age → constructor parameter.
        name = name;
    }

    // The this() syntax allows one constructor to invoke another constructor of the same class. This is known as constructor chaining.
    Student2(int marks) {
        this.marks = marks;
    }


    // method
    void displayName() {
        System.out.println("Hemanth");
    }

    void display() {
        this.displayName(); // calls the displayName() method of the current object using this keyword.
    }
}

class bike1 {
    String name;
    int price;
    // returning the current object using this
    bike1 setName(String name) {
        this.name = name;
        return this;
    }

    public void display(bike1 this) {
        System.out.println(this.name);
        System.out.println(this.price);
    }
}

// These two classes represents the passing the Current Object as a Constructor Argument
class Helper {
    Geeks obj;
    Helper(Geeks obj){
        this.obj = obj;
    }
}
class Geeks{
    int value = 10;
    void createHelper(){
        Helper h = new Helper(this); // The createHelper() method passes the current Geeks object to the Helper constructor after its initialization is complete.
        System.out.println(h.obj.value);
    }
}

public class thisKeyword {

    public static void main(String args[]) {
        Student2 s = new Student2("Hemanth",22,69);
        System.out.println(s.name); // null
        System.out.println(s.age);  // 22

        System.out.println(s.marks);

        bike1 b1 = new bike1();
        b1.setName("Hunter 350");
        b1.display();

        Geeks obj = new Geeks();
        obj.createHelper();
    }
}
