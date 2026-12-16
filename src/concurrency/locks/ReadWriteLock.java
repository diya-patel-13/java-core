package concurrency.locks;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLock {

    private int balance = 1000;
    private final ReentrantReadWriteLock lock;

    // Constructor Injection
    public ReadWriteLock(ReentrantReadWriteLock lock) {
        this.lock = lock;
    }

    // READ LOCK
    public void readBalance() {
        lock.readLock().lock();
        try {
            System.out.println( Thread.currentThread().getName() + " is reading balance: " + balance);
            Thread.sleep(2000);
        } catch (Exception e) {

        } finally {
            System.out.println("read balance finished " + Thread.currentThread().getName());
            lock.readLock().unlock();
        }
    }

    // WRITE LOCK
    public void updateBalance(int amount) {
        lock.writeLock().lock();

        try {
            System.out.println(Thread.currentThread().getName()+ " is updating balance...");
            balance = amount;
            Thread.sleep(2000);
            System.out.println("Updated balance: " + balance);

        } catch (Exception e) {

        } finally {
            lock.writeLock().unlock();
        }
    }
}