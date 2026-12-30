package JavaBasics.Practical.MultiThreadingAndSynchronization;

public class mainThread {
    public static void main(String[] args){
        Thread t = Thread.currentThread();

        System.out.println("Name: " + t.getName());
        System.out.println("Priority: " + t.getPriority());

        t.setName("Geeks");
        t.setPriority(Thread.MAX_PRIORITY);

        System.out.println("New name: " + t.getName());
        System.out.println("New priority: " + t.getPriority());
    }
}
