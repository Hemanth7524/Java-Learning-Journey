package JavaBasics.Practical.MultiThreadingAndSynchronization;

class TicketBooking implements Runnable {

    @Override
    public void run() {
        try {
            // Simulate ticket processing
            Thread.sleep(200);

            System.out.println("Main thread state: " + threadLifeCycle.mainThread.getState());

            Thread.sleep(100);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class threadLifeCycle {
    public static Thread mainThread;

    public static void main(String[] args) throws InterruptedException{
        mainThread = Thread.currentThread();
        Thread bookingThread = new Thread(new TicketBooking());

        System.out.println("Before start: " + bookingThread.getState());

        bookingThread.start();

        System.out.println("After start: " + bookingThread.getState());

        Thread.sleep(100);

        System.out.println("During processing: " + bookingThread.getState());

        // Wait for the booking thread to finish
        bookingThread.join();

        System.out.println("After completion: " + bookingThread.getState());
    }
}