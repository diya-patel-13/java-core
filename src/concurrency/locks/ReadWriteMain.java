package concurrency.locks;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteMain {

    public static void main(String[] args) {

        ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
        ReadWriteLock resource = new ReadWriteLock(lock);

        Thread t1 = new Thread(() -> resource.readBalance(), "Reader-1");
        Thread t2 = new Thread(() -> resource.readBalance(), "Reader-2");
        Thread t3 = new Thread(() -> resource.updateBalance(5000), "Writer-1");
        Thread t4 = new Thread(() -> resource.readBalance(), "Reader-3");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}