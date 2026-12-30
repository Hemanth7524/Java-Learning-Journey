package JavaBasics.Practical.MultiThreadingAndSynchronization;


class joinThreadClass extends Thread {
    public void run() {
        for (int i = 0; i < 2; i++) {
            try {
                Thread.sleep(500);
                System.out.println("Current Thread: " + Thread.currentThread().getName());
            }
            catch(Exception ex) {
                System.out.println("Exception has" + " been caught" + ex);
            }
            System.out.println(i);
        }
    }
}


public class threadMethods {

    /*public static void sleepMethod() {
        //1. The main thread prints 1.
        //2. It calls Thread.sleep(1000).
        //3. The main thread enters the TIMED_WAITING state.
        //4. After approximately one second, it becomes eligible to execute again.
        //5. It continues with the next iteration.
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
    }*/

    public static void joinMethod() {

        // - join() is an instance method.
        //- It is used to wait for another thread to complete.
        //- The thread calling join() enters the WAITING state when using join() without a timeout.
        //- With a timeout, it enters TIMED_WAITING.
        //- It throws InterruptedException.
        //- It does not terminate the target thread.

        // creating two threads
        joinThreadClass t1 = new joinThreadClass();
        joinThreadClass t2 = new joinThreadClass();
        joinThreadClass t3 = new joinThreadClass();

        // thread t1 starts
        t1.start();

        // starts second thread after when
        // first thread t1 has died.
        try {
            System.out.println("Current Thread: " + Thread.currentThread().getName());
            t1.join();
        } catch(Exception ex) {
            System.out.println("Exception has " + "been caught" + ex);
        }

        // t2 starts
        t2.start();

        // starts t3 after when thread t2 has died.
        try {
            System.out.println("Current Thread: " + Thread.currentThread().getName());
            t2.join();
        } catch(Exception ex) {
            System.out.println("Exception has been" + " caught" + ex);
        }

        // t3 starts
        t3.start();

        // After t2 has dead, t3 starts
        /*try {
            System.out.println("Current Thread: " + Thread.currentThread().getName());
            t3.join();
        } catch(Exception ex) {
            System.out.println("Exception has been" + " caught" + ex);
        }*/

        System.out.println("Main thread completed");


        //In this Java code, the main thread is always the calling thread, and t1, t2, and t3 are the target threads at each respective join() call.
        // Here is the breakdown:
        // Calling Thread: The thread that executes the join() method. In your code, every join() call
        // (t1.join(), t2.join(), and t3.join()) is written inside the main() method,
        // so the main thread is the one that calls them and pauses its own execution to wait.
        // Target Thread: The thread object on which join() is called (the thread being waited on).
        // main starts t1, then calls t1.join(). The main thread pauses until t1 finishes executing its run() method.
        // Once t1 terminates, main wakes up, starts t2, and calls t2.join().
        // Again, main pauses until t2 finishes.Once t2 terminates, main wakes up, starts t3, and calls t3.join().
        // main pauses until t3 finishes, after which the program exits.
    }

    public static void yieldMethod() {
        Thread t1 = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread 1: " + i);

                Thread.yield();
            }
        });

        Thread t2 = new Thread(() -> {

            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread 2: " + i);
            }
        });

        t1.start();
        t2.start();
    }

    public static void main(String args[]) {
        //sleepMethod();
        //joinMethod();
        yieldMethod();
    }
}
