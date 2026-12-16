package collections.advanced;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    public static void main(String[] args) throws InterruptedException {
        ConcurrentHashMap<Integer, String> employees = new ConcurrentHashMap<>();

        Thread t1 = new Thread(() -> {
            employees.put(101, "Rahul");
            employees.put(102, "Amit");
        });

        Thread t2 = new Thread(() -> {
            employees.put(103, "Priya");
            employees.put(104, "Neha");
        });

        try
        {
            t1.start();
            t2.start();
        }
        catch(Exception e){

        }

        t1.join();
        t2.join();

        System.out.println(employees);
    }
}
