package concurrency.threadpoolexecutor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;



//Future example ===> public <T> Future<T> submit(Runnable task, T result)

public class SubmitExample2 {
    public static void main(String args[])
    {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(3,5,60,
                TimeUnit.MINUTES, new ArrayBlockingQueue<>(3),
                Executors.defaultThreadFactory(),new ThreadPoolExecutor.DiscardPolicy());

        List<Integer> output = new ArrayList<Integer>();
        Future<List<Integer>> futureObj = executor.submit(new MyRunnable(output),output);

        executor.shutdown();

        try
        {
            futureObj.get();
            System.out.println(output.get(0));

            List<Integer> result = futureObj.get();
            System.out.println(result.get(0));
        }
        catch (Exception e){
        }
    }
}

class MyRunnable implements Runnable{
    List<Integer> output;

    public MyRunnable(List<Integer> output){
        this.output = output;
    }

    @Override
    public void run() {
        output.add(30);
    }
}

