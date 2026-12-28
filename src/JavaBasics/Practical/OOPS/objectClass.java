package JavaBasics.Practical.OOPS;

public class objectClass {
    String name = "Geek";

    @Override                                           // The getClass() method returns the runtime class of the object.
    public String toString(){                           // The overridden toString() method provides a readable representation of the object.
        return "Person{name='" + name + "'}";           // The Person class implicitly inherits from the Object class
    }

    public static void main(String[] args){

        Object obj = "GeeksforGeeks";
        Class<?> c = obj.getClass();
        System.out.println("Runtime Class: " + c.getName());

        objectClass p = new objectClass();

        // Display object representation
        System.out.println(p.toString());

        // Display runtime class name
        System.out.println(p.getClass().getName());
    }

}
