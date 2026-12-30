package JavaBasics.Practical.MultiThreadingAndSynchronization;

public class raceCondition {

    //int count = 30000;
    int count = 0;

    public void increment() {
        // Critical section starts
        count++;             // critical section because multiple threads can access and modify the same shared variable.
        // Critical section ends
    }

    public static void main(String args[]) {
        raceCondition obj = new raceCondition();
        raceCondition obj2 = new raceCondition();
        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                obj.increment();
            }
        };

        /*Thread t4 = new Thread(() -> {
           obj2.increment();
        });
        t4.start();*/

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.start();
        /*try {
            // Wait for all three threads to finish before printing
            t1.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }*/
        t2.start();
        /*try {
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }*/
        t3.start();

        /*try {
            t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }*/

        try {
            // Wait for all three threads to finish before printing
            t1.join();
            t2.join();
            t3.join();
            //t4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Expected count: 300000");
        System.out.println("Actual count:   " + obj.count);
        System.out.println("Actual count:   " + obj2.count);
    }
}
