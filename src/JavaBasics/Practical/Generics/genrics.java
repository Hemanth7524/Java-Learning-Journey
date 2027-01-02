package JavaBasics.Practical.Generics;


// generic class
class Box<T>{
    // Box<T> declares a generic class with the type parameter T.
    //Box<Integer> accepts Integer values, while Box<String> accepts String values.
    //The compiler prevents incompatible values from being passed to setData().
    private T data;
    public void setData(T data){
        this.data = data;
    }
    public T getData(){
        return data;
    }
}

// generic interface
interface Printable<T>{
    // The Printable<T> interface declares a generic method signature using the interface's type parameter.
    // The Printer<T> class implements the interface while retaining its generic type.
    void print(T value);
}
class Printer<T> implements Printable<T>{
    public void print(T value) {
        System.out.println(value);
    }
}

public class genrics {

    // generic method printArray
    public static < E > void printArray( E[] inputArray ) {
        // Display array elements
        for(E element : inputArray) {
            System.out.printf("%s ", element);
        }
        System.out.println();
    }

    public static void main(String[] args){

        // Box for Integer values
        Box<Integer> intBox = new Box<>();
        intBox.setData(100);

        // Box for String values
        Box<String> stringBox = new Box<>();
        stringBox.setData("Java");
        System.out.println(intBox.getData());
        System.out.println(stringBox.getData());

        Printer<String> p = new Printer<>();
        p.print("GeeksForGeeks");



        // Create arrays of Integer, Double and Character
        Integer[] intArray = { 1, 2, 3, 4, 5 };
        Double[] doubleArray = { 1.1, 2.2, 3.3, 4.4 };
        Character[] charArray = { 'H', 'E', 'L', 'L', 'O' };

        System.out.println("Array integerArray contains:");
        printArray(intArray);   // pass an Integer array

        System.out.println("\nArray doubleArray contains:");
        printArray(doubleArray);   // pass a Double array

        System.out.println("\nArray characterArray contains:");
        printArray(charArray);   // pass a Character array
    }
}


