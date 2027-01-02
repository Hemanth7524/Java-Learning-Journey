package JavaBasics.Practical.Generics;


class A{
    void displayClass(){
        System.out.println("Class A");
    }
}

class B extends A{
    @Override
    void displayClass(){
        System.out.println("Class B");
    }
}

class C extends A{
    @Override
    void displayClass(){
        System.out.println("Class C");
    }
}

// Generic class with an upper bound
class Bound<T extends A>{
    private T obj;

    Bound(T obj) {
        this.obj = obj;
    }

    void display() {
        obj.displayClass();
    }
}

public class upperBound {
    public static void main(String[] args){
        Bound<A> a = new Bound<>(new A());
        Bound<B> b = new Bound<>(new B());
        Bound<C> c = new Bound<>(new C());

        a.display();
        b.display();
        c.display();
    }
}

// T extends A specifies A as the upper bound.
// Bound<A>, Bound<B>, and Bound<C> are valid because the bound accepts A and its subclasses
// The display() method can access displayClass() because it is defined in the upper bound A.