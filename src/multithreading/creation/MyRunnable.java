package multithreading.creation;

public class MyRunnable implements Runnable{
    @Override
    public void run()
    {
        System.out.println("Task is running...");
    }
}

class RunnableMain
{
    public static void main(String[] args) {
        MyRunnable r1 = new MyRunnable();
        Thread t1 = new Thread(r1);
        t1.start();
    }
}