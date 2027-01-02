package JavaBasics.Practical.Generics;

class D{
    public void display(){
        System.out.println("Method of class A");
    }
}
interface E{
    void show();
}

// Satisfies both bounds
class F extends D implements E{
    @Override
    public void show(){
        System.out.println("Method of interface B");
    }
}

// Generic class with multiple bounds
class multiBound<T extends D & E>{
    private T obj;
    multiBound(T obj){
        this.obj = obj;
    }
    public void execute(){
        obj.display();
        obj.show();
    }
}

public class multipleBounds {
    public static void main(String[] args){
        multiBound<F> obj = new multiBound<>(new F());
        obj.execute();
    }
}
