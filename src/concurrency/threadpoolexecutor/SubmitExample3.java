package concurrency.threadpoolexecutor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;


//Callable Example ==>  public <T> Future<T> submit(Callable<T> task)

public class SubmitExample3 {
    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(1,1,20,
                TimeUnit.MINUTES, new ArrayBlockingQueue<>(10),
                Executors.defaultThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());

        Future<List<Integer>> futureObj = executor.submit(()->
        {
            List<Integer> output = new ArrayList<Integer>();
            for(int i=1;i<10;i++)
            {
                output.add(i*100);
            }
            return output;
        });

        executor.shutdown();

        try
        {
            List<Integer> result = futureObj.get();
            System.out.println(result.get(0));
        }
        catch (Exception e) {
        }
    }
}

