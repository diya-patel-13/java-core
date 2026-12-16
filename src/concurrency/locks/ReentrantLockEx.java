package concurrency.locks;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockEx{

    public void method1(ReentrantLock lock)
    {
        try{
            System.out.println("inside Method1 " +  Thread.currentThread().getName());
            lock.lock();
            System.out.println("lock aquired " +  Thread.currentThread().getName());
            method2(lock);
        }
        finally {
            lock.unlock();
            System.out.println("method1 Completed " + Thread.currentThread().getName());
        }
    }

    public void method2(ReentrantLock lock)
    {
        lock.lock();
        try{
            System.out.println("inside Method2 " + Thread.currentThread().getName());
        }
        finally {
            lock.unlock();
            System.out.println("method2 Completed " + Thread.currentThread().getName());
        }
    }
}
