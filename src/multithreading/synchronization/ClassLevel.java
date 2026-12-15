package multithreading.synchronization;

class BankAccount1
{
    private static int balance = 1000;

    public static synchronized void withdraw(int amount)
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

    public static int getBalance() {
        return balance;
    }
}


public class ClassLevel {
    public static void main(String[] args) throws InterruptedException{
        // Two different objects still not allowed
        BankAccount1 account1 = new BankAccount1();
        BankAccount1 account2 = new BankAccount1();

        Thread thread1 = new Thread(() -> account1.withdraw(700), "Thread-1");
        Thread thread2 = new Thread(() -> account2.withdraw(500), "Thread-2");

        thread1.start();
        thread2.start();

        thread1.join();
        thread1.join();

        System.out.println("Final balance: " + BankAccount1.getBalance());
    }
}



