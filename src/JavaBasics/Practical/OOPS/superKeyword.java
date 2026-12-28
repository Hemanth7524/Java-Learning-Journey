package JavaBasics.Practical.OOPS;

class vehic{
    int maxSpeed = 120;

    String name;

    vehic() {   // String name
        System.out.println("Parent constructor");
    }

    void message(){
        System.out.println("This is Person class");
    }
}
class lorry extends vehic{
    int maxSpeed = 180;

    lorry() { // String name
        //super(name);                  // super() invokes the parent class constructor
        //this.name = name;
        System.out.println("Child constructor");
    }

    @Override
    void message(){
        System.out.println("This is Student class");
    }

    void display(){
        message();         // This method access the child class method
        super.message();   // The super keyword provides access to the parent method.
        System.out.println("Maximum Speed: " + super.maxSpeed);    // The super keyword provides access to the parent variable.
    }
}

public class superKeyword {
    public static void main(String args[]) {
        lorry lor = new lorry();
        lor.display();
        lor.message();
    }
}
