1. Process : A process is a program that is currently executing in the operating system.
    Suppose you open these applications on your computer:
    - Google Chrome
    - IntelliJ IDEA
    - Spotify
    - Notepad
     Each running application operates as a process.

    A process has its own resources, such as:
    - Memory space
    - Program instructions
    - Data
    - Operating system resources
    Ex : when you open IntelliJ IDEA, the operating system creates a process and allocates the necessary resources to execute it.

2. Thread : A thread is the smallest unit of execution within a process.   
   A thread in Java is a unit of execution within a process. Threads allow multiple tasks to execute concurrently,
   such as background processing, network requests, and file operations.
   Threads share the memory and resources of their process.
   Each thread has its own execution stack and program counter.
   A process represents a running application, whereas a thread represents an execution path inside that application.
   When you open IntelliJ IDEA, multiple activities happen:
   - One thread handles user interactions.
   - Another thread performs background indexing.
   - Another thread handles code analysis.
   - Another thread may perform file operations.
     Threads belonging to the same process share certain resources:
   - Heap memory
   - Objects
   - Static variables
   - Class-level data
     However, each thread has its own:
   - Stack memory
   - Local variables
   - Method execution information
   - Program counter

   3. Multithreading : Multithreading in Java is a feature that enables a program to run multiple threads simultaneously, allowing 
   tasks to execute in parallel and utilize the CPU more efficiently. A thread is a lightweight, independent unit of execution 
   inside a program (process).

    Multithreading is the ability of a program to execute multiple threads concurrently.

    Threads allow parallel execution of tasks.
    A process can have multiple threads.
    Each thread runs independently but shares the same memory.

    Imagine you are downloading three files.
    Without multithreading:
    - Download file 1.
    - After completing file 1, download file 2.
    - After completing file 2, download file 3.
    With multithreading:
    - Thread 1 downloads file 1.
    - Thread 2 downloads file 2.
    - Thread 3 downloads file 3.
    Example: Imagine a restaurant kitchen. Multiple chefs (threads) are preparing different dishes at the same time. 
    This speeds up service and utilizes all available resources (CPU).

                           Main Program 
                                |
               _________________________________
              |          |          |           |
            Thread1    Thread2    Thread3    Thread4
              |          |          |           | 
             run()      run()      run()       run()
             |           |          |           |
              ----------------------------------
                               |
                          Concurrent Execution

Concurrency: Multiple tasks make progress during overlapping periods. The CPU may switch between threads.
Parallelism: Multiple tasks actually execute simultaneously, typically using multiple CPU cores.

- Single-core CPU: Threads can execute concurrently through context switching.
- Multi-core CPU: Threads can potentially execute in parallel.

4. Thread Life Cycle : The thread life cycle describes the different states a thread goes through, from its creation until its execution finishes.
    In Java, a thread has 6 official states, represented by the Thread.State enum.
    The lifecycle of a thread in Java describes its states from creation to termination. Java defines six thread states through the Thread.State enum.
    Methods such as start(), sleep(), wait(), and join() can trigger state transitions.
    The getState() method returns the current state of a thread.
    1. New : A thread is in the NEW state when its Thread object has been created but the start() method has not yet been called.
       When we create a thread object using the Thread class, it enters the NEW state.
       Thread t1 = new Thread();
        - Thread object is created.
        - Thread execution has not started.
        - The start() method has not been called.
        public static final Thread.State NEW
    2. Runnable : Thread state for a runnable thread. A thread in the runnable state is executing in the Java virtual machine 
       but it may be waiting for other resources from the operating system such as a processor.
       When we call the start() method, the thread enters the RUNNABLE state.
       t1.start();
       The RUNNABLE state means the thread is eligible to execute or is currently executing.
       Java does not have a separate official RUNNING state. Both ready-to-run and currently-running threads are represented by RUNNABLE.
       public static final Thread.State RUNNABLE
    3. Blocked : A thread is in the blocked state when it is waiting to acquire a lock that is currently held by another thread.
       A thread enters the BLOCKED state when it is waiting to acquire a monitor lock to enter a synchronized block or method.
       A thread wants to access a synchronized section, but another thread already holds the required lock.
       public static final Thread.State BLOCKED
    4. Waiting : A thread enters the WAITING state when it waits indefinitely for another thread to perform a particular action.
       Thread state for a waiting thread. A thread is in the waiting state due to calling one of the following methods:
       Object.wait with no timeout
       Thread.join with no timeout
       LockSupport.park
       public static final Thread.State WAITING
    5. Timed Waiting : A thread enters TIMED_WAITING when it waits for a specified period.
       Thread state for a waiting thread with a specified waiting time. A thread is in the timed waiting state due to calling 
       one of the following methods with a specified positive waiting time:
       Thread.sleep
       Object.wait with timeout
       Thread.join with timeout
       LockSupport.parkNanos
       LockSupport.parkUntil
       public static final Thread.State TIMED_WAITING
    6. Terminated : Thread state for a terminated thread. The thread has completed execution.
       When a thread finishes executing its run() method, it enters the TERMINATED state.
       After the run() method finishes, the thread becomes TERMINATED.
       Calling start() on the same thread object (terminated thread object) again throws IllegalThreadStateException.
       public static final Thread.State TERMINATED 
    Note : start() initiates a separate thread of execution, whereas run() is just a normal method invocation.

5. Java Thread Class : The Thread class represents a thread of execution within a program. It allows applications to perform 
    multiple tasks concurrently and is available in the java.lang package.
    Threads can be created by extending Thread or passing a Runnable implementation to its constructor.
    The start() method schedules a new thread to execute its run() method.
    The Thread class implements the Runnable interface and provides methods for creating, starting, monitoring, and controlling threads.
    Note : Calling t.run() executes like a normal method, not as a separate thread. To start a new thread, t.start() should be used instead of t.run().
    Java provides a built-in class called Thread inside the java.lang package.
    This class represents a thread of execution and provides methods to create, start, manage, and control threads.
    Thread class provides different constructors.
    It provides different methods.
    Thread.currentThread() : It returns the Thread object representing the thread that is currently executing.
    

6. Creating Threads using the Thread Class : We create a class that extends Thread and override its run() method to define the 
    task. Then, we make an object of this class and call start(), which automatically calls run() and begins the thread’s execution.
    A Thread object can be started only once.
    Steps : 
    1. Create a class that extends the Thread class. Inherits the properties and methods of the Thread class.
    2. Override the run() method. The run() method contains the task that the thread needs to execute. When the thread starts, the JVM invokes this method on the new thread.
    3. Write the task that the thread should execute inside run().
    4. Create an object of your class. This creates a thread object. At this point, the thread is in the NEW state. Its object represents the thread and contains the task implementation.
    5. Call the start() method. This requests the JVM to start a new thread of execution. The new thread eventually executes the overridden run() method.
    
7. Creating Thread by Implementing the Runnable Interface : We create a new class which implements java.lang.Runnable interface 
    and define the run() method there. Then we instantiate a Thread object and call start() method on this object.
    Runnable interface : Runnable is a functional interface available in the java.lang package.
    The Runnable interface is part of the java.lang package and is used to define a task that can be executed by a thread. 
    It provides a way to achieve multithreading by separating the task logic from the thread execution mechanism.
    It contains a single abstract method run() that holds the code executed by the thread.
    It is preferred over extending the Thread class as it supports better design and flexibility.
    It represents a task that can be executed by a thread.
    It contains one abstract method:
    public interface Runnable {
        public abstract void run();
    }
    Steps : 
    1. Create a class that implements the Runnable interface. It implements Runnable, it must provide an implementation of the run() method.
    2. Override the run() method. It defines the task inside run().
    3. Create an object of your class.  At this point, we have only created a task. We haven't created or started a new thread yet.
    4. Pass that object to the Thread class constructor. The Thread class provides a constructor that accepts a Runnable object.
    5. Call start() using the Thread object. When we call start(), a new thread is started, and that thread executes the run() method of the supplied Runnable object.
    Runnable using Lambda Expression : Since Runnable is a functional interface, we can implement it using a lambda expression.
    Handling Exception in Runnable : In Java, exceptions in a Runnable must be handled inside the run() method because run() 
      cannot throw checked exceptions. If not handled, the exception terminates the thread.
    
    Thread Class vs Runnable Interface : 
    - Thread class: Combines the task and thread representation in the same class.
    - Runnable interface: Separates the task from the thread that executes it.
      Feature	             Thread class	                             Runnable interface
      Type	                   Class	                                     Interface
      Declaration	         extends Thread	                               implements Runnable
      Task implementation	Inside Thread subclass	                       Inside Runnable implementation
      Thread creation	    Create subclass object	                       Pass Runnable to Thread
      Inheritance	        Cannot extend another class	                   Can extend another class
      Multiple threads	    Separate Thread objects	                       Can share one Runnable object
      Functional interface	     No	                                             Yes
      Lambda support	     Not directly through Thread inheritance	    Yes, through Runnable
      Flexibility	           Less flexible	                               More flexible

    Use Thread class when:
     - You specifically need to customize a Thread subclass.
     - You have a particular reason to extend Thread.
     - You don't need to extend another class.
    Use Runnable when:
     - You want to separate task implementation from thread management.
     - You want to reuse a task.
     - You need to extend another class.
     - You want to use lambda expressions.
     - You want to submit tasks to an ExecutorService.
   
    Thread.start() vs Thread.run()
    The start() and run() methods of the Thread class are used in Java multithreading. The start() method begins execution in a 
    new thread, while directly calling run() executes the task in the current thread.
    The start() method can be called only once on a Thread object.
    The run() method defines the task to be executed by a thread.
    Thread.start() : The purpose of start() is to create a separate call stack for the thread. A separate call stack is 
      created by it, and then run() is called by JVM. The main purpose of the start() method is to create a separate call stack 
      for a new thread. When start() is invoked:
      JVM creates a new thread.
      A separate call stack is allocated for that thread.
      The JVM internally calls the run() method.
    Thread.run() : The run() method of the Thread class contains the task performed by a thread. When called directly on a 
      platform thread, it behaves like a regular method call without starting a new thread.
      Calling run() twice executes the task twice in the main thread.


https://chatgpt.com/c/6b33856b-8780-83e9-b94d-54130d5651a5
    sleep() method : The sleep() method temporarily pauses the execution of the currently executing thread for a specified amount of time.
    It is a static method of the Thread class.
    The Thread.sleep() method in Java is used to pause the execution of the currently running thread for a specified amount of 
    time. After the sleep duration ends, the thread becomes runnable again and continues execution based on thread scheduling.
    Throws InterruptedException if another thread interrupts during sleep.
    Actual sleep duration may vary based on system load; higher load increases sleep time.
    syntax : Thread.sleep(milliseconds);
    It pauses the currently executing thread.
    If a thread is sleeping while holding a synchronized lock, it continues to hold that lock.
    join() method : The join() method allows one thread to wait until another thread completes its execution.
    The join() method is used to make the current thread wait until the target thread completely finishes its execution. 
    Waits until the thread completely finishes
    In simple words : One thread tells another thread: "I'll wait until you finish your work."
    join() is an instance method.
    The current thread goes into a waiting state
    It waits until the target thread finishes execution
    Execution resumes after the thread is terminated
    Helps in maintaining proper sequence between threads
    yield() method : The yield() method is a static method of the Thread class.
    The yield() basically means that the thread is not doing anything particularly important and if any other threads or 
    processes need to be run, they should run. Otherwise, the current thread will continue to run.
    "I'm willing to give another thread an opportunity to execute."
    Because yield() does not guarantee that another thread will execute immediately. The thread scheduler may:
      - Schedule another thread.
      - Continue executing the same thread.
      - Choose a different eligible thread.
    1. yield() is a static method.
    2. It gives a hint to the thread scheduler.
    3. It does not guarantee that another thread will execute.
    4. The current thread remains in the RUNNABLE state.
    5. It does not make the thread enter WAITING or TIMED_WAITING.
    6. It does not release any locks held by the current thread.
    
8. Thread Priority : Thread priority is a numerical value ranging from 1 to 10 that indicates the scheduling preference of a 
    platform thread. It may influence the thread scheduler but does not guarantee execution order.
    Platform threads normally inherit the priority of their creating thread.
    Virtual threads have a fixed priority of 5, which cannot be changed.
    Every thread has a priority value that indicates its relative importance to the thread scheduler.
    Higher priority does not guarantee that a thread will execute first or get more CPU time.
    Thread.MIN_PRIORITY	    1
    Thread.NORM_PRIORITY	5
    Thread.MAX_PRIORITY     10
    A newly created platform thread normally inherits the priority of the thread that creates it.
    By default, a newly created thread normally inherits the priority of its parent thread. If the parent has normal priority (5), the child also gets priority 5.
    Java provides two methods to manage thread priorities.
    setPriority() method : The setPriority() method is used to assign a priority to a thread.
    threadObject.setPriority(priorityValue);
    getPriority() method : The getPriority() method returns the current priority of a thread.
    threadObject.getPriority();
    1. Priority values must be between 1 and 10.
    2. Default priority is normally 5 when the parent thread has normal priority.
    3. Higher priority does not guarantee earlier execution.
    4. Priority is a scheduling hint, not a guarantee.
    5. Calling setPriority() with a value outside 1–10 throws IllegalArgumentException.
    6. Thread priorities can behave differently across operating systems and JVM implementations.

9. Main Thread : The main thread is the initial thread that typically executes the main() method when a Java application starts. 
    It can create and start additional threads during program execution.
    Its default name is main and its normal priority is 5.
    The JVM typically continues running until all started non-daemon threads terminate, unless explicit shutdown occurs.
    Accessing the Main Thread : The Thread.currentThread() method returns a reference to the currently executing thread.
    Creating a Thread from the Main Thread : 
      The main thread can create additional threads to execute tasks concurrently. 
      A newly created platform thread normally inherits the priority of its creating thread.
    Deadlock in the Main Thread : A main thread can become indefinitely blocked if it calls join() on itself.
    Thread.currentThread().join();

10. Synchronization in Java : Synchronization in Java controls access to shared resources when multiple threads execute 
    concurrently. It helps prevent race conditions by coordinating access to critical sections.
    Can be applied to methods or specific blocks of code
    Method synchronization locks the entire method
    Block synchronization locks only the critical section
    Synchronization is a mechanism in Java that controls access to shared resources when multiple threads are executing concurrently.
    It helps ensure that only one thread at a time executes a particular synchronized section of code while holding the same lock.
    Provides object-level and class-level locking through the synchronized keyword.
    Establishes memory visibility guarantees between threads acquiring and releasing the same lock.
    Suppose three threads access the same Counter object and each thread calls increment() 10,000 times.
    But sometimes, the actual result might be less than 30000.
    Because count++ is not one indivisible operation. It involves:
    1. Reading the current value of count.
    2. Increasing the value by 1.
    3. Writing the updated value back.
    Two threads can interfere with each other's operations, causing updates to be lost.
    This problem is called a race condition.
    Race Condition : A race condition occurs when multiple threads access shared data concurrently, and the final result 
    depends on the timing or ordering of their execution.
    Critical Section : A critical section is a portion of code that accesses or modifies shared resources and must be 
    protected from unsafe concurrent execution.
    The code that needs protection when multiple threads access shared data is called a critical section.
    critical section because multiple threads can access and modify the same shared variable.
    A thread entering a synchronized method/block acquires a lock, it releases it upon exit.
    Instance methods/blocks: Acquire object-level lock.
    Static methods/blocks: Acquire class-level lock.
    Synchronization on null objects throws NullPointerException.
    wait(), notify(), and notifyAll() are key methods in synchronization.
    Avoid synchronizing non-final fields to prevent threads from locking different objects.
    synchronized keyword cannot be applied to variables.
    
11. Synchronized Methods : A synchronized method is a method declared using the synchronized keyword.
    It allows only one thread at a time to execute that method on a particular object.
    To synchronize a method, add the synchronized keyword. This ensures that only one thread can execute the method at a time.
    syntax : synchronized void methodName() {
                // Critical section
             }
12. synchronized block : A synchronized block is a block of code protected using the synchronized keyword.
    Block synchronization is used when only part of a method contains critical code. This improves performance by allowing 
    threads to execute non-critical code concurrently.
    a synchronized block allows us to protect only a specific portion of a method.

13. Static Synchronization : Static synchronization in Java is used to control access to shared resources at the class level. 
    It ensures that only one thread can execute a static synchronized method at a time, regardless of the number of objects.
    Provides a class-level lock instead of object-level lock
    Only one thread can execute the static synchronized method at a time
    Maintains proper synchronization even when multiple objects are created

14. Object-level lock (Instance lock) : An object-level lock is associated with an individual object created from a class.
    When a thread enters a synchronized instance method, it acquires the lock of that particular object.
    Object-level locking in Java controls concurrent access at the instance level, ensuring safe interaction with object data 
    in multithreaded environments. It allows threads to coordinate execution when working on the same object. 
    This mechanism helps maintain consistency without affecting other object instances.
    Applied using synchronized on non-static methods or blocks
    Ensures mutual exclusion only for threads accessing the same object
    Other threads must wait until the lock is released
    Every object has its own intrinsic lock.
    Both threads access the same object c1.
    - T1 acquires the lock of c1.
    - T2 tries to acquire the same lock and waits.
    - T1 finishes and releases the lock.
    - T2 acquires the lock and executes.
      Therefore, both threads cannot execute the synchronized method simultaneously on c1.
    if we create two objects for two threads
    - T1 acquires the lock of c1.
    - T2 acquires the lock of c2.
    different locks

14. Class-level lock (Class lock) : A class-level lock is associated with the Class object representing a particular class.
    we use static synchronized to acquire the class-level lock.
    Class level lock is a lock on the Class object, used when working with static synchronized methods or blocks. 
    Only one thread can execute any static synchronized code of a class at a time, regardless of number of objects.
    It is mainly used to protect shared static data.
    Lock is applied on the class, not on objects (common for all instances).
    Achieved using static synchronized methods or synchronized(ClassName.class) block.
    Ensures only one thread executes static synchronized code at a time.
    
15. Deadlock : A deadlock is a situation where two or more threads are permanently waiting for each other to release locks, 
    and none of them can proceed.
    Thread 1 is waiting for Thread 2, and Thread 2 is waiting for Thread 1. Both are stuck indefinitely.
    Commonly occurs when threads acquire multiple locks in different orders.
    Can be detected using JVM thread dumps and prevented through appropriate locking strategies.
    Preventing Deadlocks
    Acquire multiple locks in a consistent order across all threads.
    Avoid unnecessary nested locks to reduce circular dependencies.
    Keep synchronized blocks short to reduce lock contention.
    Use ReentrantLock.tryLock() with a timeout and release previously acquired locks if another lock cannot be obtained.
    Use higher-level concurrency utilities to reduce manual lock management.

Chatgpt link : https://chatgpt.com/c/6b34b4e5-6e34-83e9-bfab-225183263bbf










