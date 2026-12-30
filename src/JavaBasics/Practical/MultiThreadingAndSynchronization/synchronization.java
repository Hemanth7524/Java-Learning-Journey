package JavaBasics.Practical.MultiThreadingAndSynchronization;

import java.util.ArrayList;
import java.util.List;

class Line {
    // without synchronized : Threads t1 and t2 access the method concurrently, causing mixed output.
    // with synchronized: Only one thread executes the method at a time, ensuring data consistency.
    synchronized public void getLine() {
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
            try { Thread.sleep(1000); }
            catch (Exception e) { System.out.println(e); }
        }
    }
}

class Train extends Thread {
    Line line;

    Train(Line line) {
        this.line = line;
    }

    public void run() {
        line.getLine();
    }
}

class syncBlock {
    String name = "";
    public int count = 0;

    // - this refers to the current object.
    //- Java acquires the current object's monitor lock.
    //- Only one thread holding that object's lock can execute a synchronized section guarded by that same lock.
    //- After the block finishes, Java automatically releases the lock.

    public void geekName(String name, List<String> list) {
        synchronized(this) {
            this.name = name;
            count++;
        }
        list.add(name);
    }
}

public class synchronization {
    public static void main(String[] args) {
        /*Line obj = new Line();
        Train t1 = new Train(obj);
        Train t2 = new Train(obj);
        t1.start();
        t2.start();*/

        syncBlock sb = new syncBlock();
        List<String> list = new ArrayList<>();             //

        sb.geekName("Mohit", list);
        System.out.println(sb.name);


    }
}
