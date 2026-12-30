package JavaBasics.Practical.MultiThreadingAndSynchronization;

class threadPriorityClass extends Thread{
    @Override
    public void run(){
        System.out.println(getName() + ": " + getPriority());
    }
}

public class threadPriority {
    public static void main(String args[]) {
        threadPriorityClass t1 = new threadPriorityClass();
        threadPriorityClass t2 = new threadPriorityClass();
        threadPriorityClass t3 = new threadPriorityClass();

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();

        try {
            t1.join();
        }catch (InterruptedException e) {

        }

        t2.start();

        try {
            t2.join();
        }catch (InterruptedException e) {

        }

        t3.start();

        try {
            t3.join();
        }catch (InterruptedException e) {

        }


        Thread.currentThread().setPriority(7);

        threadPriorityClass t4 = new threadPriorityClass();
        System.out.println(t4.getPriority());
    }
}
