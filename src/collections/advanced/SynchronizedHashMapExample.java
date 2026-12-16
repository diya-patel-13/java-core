package collections.advanced;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class SynchronizedHashMapExample {
    public static void main(String[] args) {
        Map<Integer, String> map = Collections.synchronizedMap(new HashMap<>());

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                map.put(i, "Java");
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 6; i <= 10; i++) {
                map.put(i, "Python");
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        }
        catch (Exception e)
        {
        }

        System.out.println(map);
    }
}
