package JavaBasics.Practical.MultiThreadingAndSynchronization;

// Creating thread using thread class
class extendThreadClass extends Thread {

    // We created three different thread objects and started all three.
    //
    //Each thread executes its own run() method.
    //
    //Important: Thread execution order is not guaranteed. The output order can vary depending on thread scheduling.

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is Running");
    }
}

// Creating thread by implementing the runnable interface
class MyTask implements Runnable {

    // We created only one Runnable object, but passed it to three different Thread objects.
    //
    //This means all three threads execute the same task object's run() method.
    //
    //This is possible because a Runnable object represents the task, not the thread itself.
    //
    //Also, if the task object contains instance variables, those variables are shared between these threads. This becomes important when we study synchronization.

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName());
        }
    }
}

public class thread {

    public static void main(String[] args) {
        /* extendThreadClass thread1 = new extendThreadClass();
        extendThreadClass thread2 = new extendThreadClass();
        extendThreadClass thread3 = new extendThreadClass();
        extendThreadClass thread4 = new extendThreadClass();

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start(); */


        MyTask task = new MyTask();

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.setName("Worker-1");
        t2.setName("Worker-2");
        t3.setName("Worker-3");

        t1.start();
        t2.start();
        t3.start();

        // This code creates a Runnable using a lambda expression, where the lambda body represents the run() method logic.
        // The Runnable is passed to a Thread object, and calling start() creates a new thread that executes the code inside
        // the lambda.

        Runnable task1 = () -> {   //- Runnable task represents the task. //- () -> represents the implementation of the run() method.
            System.out.println("Task executing using the lambda expression");
        };

        Thread t = new Thread(task1);   //- new Thread(task) creates the thread.
        t.start();                         //- start() starts its execution.


    }
}
