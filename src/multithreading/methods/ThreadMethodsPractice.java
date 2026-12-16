package multithreading.methods;

public class ThreadMethodsPractice {

    //life cycle methods
    public static void lifeCycleMethods() throws InterruptedException
    {
        Thread thread = new Thread(()-> {
            System.out.println("Thread started");

            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e)
            {
                System.out.println("Thread Intrupted");
                Thread.currentThread().interrupt();
            }
            System.out.println("Thread Complete");
        });

        thread.setName("Worker-Thread");

        System.out.println("Name: " + thread.getName());
        System.out.println("State: " + thread.getState());

        thread.start();

        System.out.println("Alive: " + thread.isAlive());

        thread.join();
        System.out.println("Final state: " + thread.getState());
    }

    //current Thread info
    public static void threadInformation()
    {
        Thread currentThread = Thread.currentThread();

        System.out.println("Thread Name: " + currentThread.getName());
        System.out.println("Thread ID: " + currentThread.getId());
        System.out.println("Thread State: " + currentThread.getState());
        System.out.println("Thread Priority: " + currentThread.getPriority());
        System.out.println("Is Daemon: " + currentThread.isDaemon());

        currentThread.setPriority(Thread.MAX_PRIORITY);

        Thread.yield();
    }

    //Interrupt methods
    public static void interruptMethods() throws InterruptedException{
        Thread thread = new Thread(() -> {
            while(!Thread.currentThread().isInterrupted())
            {
                System.out.println("Working...");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println("Sleep interrupted");
                    // Restore interrupt status
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("Thread stopped gracefully");
        });

        System.out.println("thread started");
        thread.start();
        Thread.sleep(3000);
        System.out.println("thread waiting for intrupt");

        thread.interrupt();
        thread.join();
        System.out.println("Interrupted: " + thread.isInterrupted());

        // interrupted() checks and clears current thread's flag
        System.out.println("Main interrupted: " + Thread.interrupted());
    }

    // 4. Daemon Thread
    public static void daemonThread() {
        Thread thread = new Thread(() -> {
            while (true) {
                System.out.println("Daemon thread running");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        // Must be called before start()
        thread.setDaemon(true);
        System.out.println("Is daemon: " + thread.isDaemon());
        thread.start();
    }

//    wait() and notify()
    public static void waitNotify() throws InterruptedException {
        Object lock = new Object();
        Thread thread = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Thread is waiting");
                    lock.wait();
                    System.out.println("Thread received notification");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        thread.start();
        // Give the worker time to enter wait()
        Thread.sleep(1000);

        synchronized (lock) {
            System.out.println("Main thread notifying");
            lock.notify();
        }
        thread.join();
    }

    public static void main(String[] args) throws InterruptedException {

//        lifeCycleMethods();

//         threadInformation();
//         interruptMethods();
//         daemonThread();
         waitNotify();

    }
}
