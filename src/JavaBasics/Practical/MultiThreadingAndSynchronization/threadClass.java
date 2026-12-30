package JavaBasics.Practical.MultiThreadingAndSynchronization;

class MyThread extends Thread {
    //MyThread extends the Thread class and overrides its run() method.
    //thread1 and thread2 create two independent threads of execution.
    //start() starts each thread, while run() contains the task performed by that thread.
    //Thread.sleep(500) pauses the currently executing thread for approximately 500 milliseconds.

    @Override
    public void run(){
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - Count: " + i);
            try{
                // Pause for 500 milliseconds
                Thread.sleep(500);
            } catch (InterruptedException e) {
                // Restore the interrupt status
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}

public class threadClass {
    public static void main(String[] args) {
        MyThread thread1 = new MyThread();
        MyThread thread2 = new MyThread();

        thread1.setName("Thread 1");
        thread2.setName("Thread 2");

        // Start both threads
        thread1.start();
        thread2.start();
    }
}
