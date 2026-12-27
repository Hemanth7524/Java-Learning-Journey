package JavaBasics.Practical.OOPS;

//default constructor class
class bike {
    String name;

    // The Java compiler provides a default constructor because we haven't declared any constructor ourselves.
}

//No-Argument Constructor
class car {
    String name;

    public car() {
        System.out.println("No-argument constructor executed");
        // Assigns "mahindra" to name.
        name = "mahindra";
    }
}

// Parameterized Constructor
class Student1 {

    String name;
    int age;
    int rollNumber;

    public Student1(String n, int a, int r) {
        // String n receives the student's name.
        // int a receives the student's age.
        // int r receives the student's roll number.
        name = n;
        age = a;
        rollNumber = r;
    }

    public void displayDetails() {
        System.out.println("Details");
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.rollNumber);
    }
}

// Copy Constructor
class dog {
    String name;
    int age;

    public dog(String s, int n) {
        name = s;
        age = n;
    }

    public dog(dog d) {
        name = d.name;
        age = d.age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

}

// Private Constructor
class cat {
    private cat() {
        // A private constructor restricts object creation from outside its own class.
        System.out.println("This is a private constructor");
    }
}

// constructor overloading
class store {
    String name;
    int price;

    // no-args constructor
    public store() {

    }

    // one-args constructor
    public store(String s) {
        name = s;
    }

    // parameterized constructor
    public store(String s, int p) {
        name = s;
        price = p;
    }
    void display() {

        System.out.println(name + " " + price);
    }
}

public class constructor {

    public static void main(String[] args) {
        Student1 s1 = new Student1("Hemanth",24,101);
        Student1 s2 = new Student1("Rahul", 22, 102);
        s1.displayDetails();
        s2.displayDetails();
        bike b = new bike();
        //The constructor initializes the object, while Java's default field initialization gives:
        //- name = null
        System.out.println("The value is from the default constructor class " + b.name);

        car c = new car();  // Initializes instance variables with default values.
        System.out.println("The value is from the no-args constructor class " + c.name);

        dog d1 = new dog("chinmai", 22);
        dog d2 = new dog(d1);
        /*
            In this example, d1 is the original object created using the parameterized constructor.
            The statement dog d2 = new dog(d1); invokes the copy constructor, which copies the values of name and age
            from d1 to d2. As a result, d2 becomes a separate object containing the same data as d1.
        */
        d1.display();
        d2.display();

        // constructor overloading
        store st1 = new store();
        store st2 = new store("chilli-powder");
        store st3 = new store("rice",2000);

        st1.display();
        st2.display();
        st3.display();

        //  cat cat1 = new cat();  // the constructor is private, it can only be accessed from within the Student class. The Main class cannot call it.
    }
}
