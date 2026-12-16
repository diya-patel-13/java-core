package multithreading.synchronization;

class BankAccount
{
    private int balance = 1000;

    public synchronized void withdraw(int amount)
    {
        String threadName = Thread.currentThread().getName();

        if (balance >= amount) {
            System.out.println(threadName + " is withdrawing money");
            balance = balance - amount;

            System.out.println(threadName + " completed withdrawal. Balance: " + balance);
        } else {
            System.out.println(threadName + ": Insufficient balance");
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class ObjLevel{
    public static void main(String[] args) throws InterruptedException{
        BankAccount account = new BankAccount();
//        BankAccount account1 = new BankAccount();

        Thread thread1 = new Thread(() -> account.withdraw(700), "Thread-1");
//        Thread thread2 = new Thread(() -> account1.withdraw(500), "Thread-2");
        Thread thread2 = new Thread(() -> account.withdraw(500), "Thread-2");

        thread1.start();
        thread2.start();

        thread1.join();
        thread1.join();

        System.out.println("Final balance: " + account.getBalance());
//        System.out.println("Final balance: " + account1.getBalance());
    }
}
