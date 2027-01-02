package JavaBasics.Practical.MultiThreadingAndSynchronization;

public class objectLock implements Runnable {

    // Method of this class
    public void run() { Lock(); }

    // Synchronization of non-static methods
    // (object lock) as different synchronized
    // non-static methods are called in both threads

    // Then both threads need to acquire the object lock
    // After one is acquired, the other thread must wait
    // for one thread to finish the executing
    // before the other thread starts to execute.
    public void Lock()
    {
        System.out.println(
                Thread.currentThread().getName());
        synchronized (this)
        {
            System.out.println(
                    "in block "
                            + Thread.currentThread().getName());
            System.out.println(
                    "in block "
                            + Thread.currentThread().getName()
                            + " end");
        }
    }

    // Main driver method
    public static void main(String[] args)
    {
        // Creating an object of above class
        // in the main() method
        objectLock g = new objectLock();

        // Sharing the same object across two Threads

        // Here, t1 takes g
        Thread t1 = new Thread(g);

        // Here, t2 takes g
        Thread t2 = new Thread(g);

        // Creating another object of above class
        objectLock g1 = new objectLock();

        // Here, t3 takes g1
        Thread t3 = new Thread(g1);

        // setname() method is used to change
        // name of the thread
        t1.setName("t1");
        t2.setName("t2");
        t3.setName("t3");

        // start() method beginning the execution of threads
        // as JVM calls the run() method of thread
        t1.start();
        t2.start();
        t3.start();

        // Threads t1 and t2 share the same object (g), so they compete for the same object lock and execute the synchronized block one at a time
        //Thread t3 uses a different object (g1), so it gets a separate lock and can execute independently
        //This shows that object-level lock works per object, not per class
    }
}
