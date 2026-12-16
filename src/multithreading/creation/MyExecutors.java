package multithreading.creation;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MyExecutors {
    public static void main(String[] args) {
        ExecutorService ex1 = Executors.newFixedThreadPool(3);

        Runnable task1 = () -> System.out.println("Task 1 Running");
        Runnable task2 = () -> System.out.println("Task 2 Running");
        Runnable task3 = () -> System.out.println("Task 3 Running");

        ex1.submit(task1);
        ex1.submit(task2);
        ex1.submit(task3);
        ex1.shutdown();
    }
}
