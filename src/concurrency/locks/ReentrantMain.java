package concurrency.locks;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantMain {
    public static void main(String[] args) {
        ReentrantLock lock = new ReentrantLock();
        ReentrantLockEx obj =  new ReentrantLockEx();

        Thread t1 = new Thread(()-> {
            obj.method1(lock);
        });


        Thread t2 = new Thread(()-> {
            obj.method1(lock);
        });

        t1.start();
        t2.start();
    }
}

