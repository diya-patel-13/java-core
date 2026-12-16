package concurrency.threadpoolexecutor;

import java.util.concurrent.*;


//Future example ===> public Future<?> submit(Runnable task)

public class SubmitExample1 {
    public static void main(String[] args) {

        ThreadPoolExecutor executor = new ThreadPoolExecutor(1,1,20,
                TimeUnit.MINUTES, new ArrayBlockingQueue<>(10),
                Executors.defaultThreadFactory(), new ThreadPoolExecutor.DiscardPolicy());

        Future<?> obj = executor.submit(() -> {
            try {
                Thread.sleep(7000);
                System.out.println("this is task, which is executed by Thread");
            }
            catch (Exception e) {
            }
        });
        executor.shutdown();

        System.out.println("is Done "+ obj.isDone());

        try
        {
            obj.get(2,TimeUnit.SECONDS);
        }
        catch (TimeoutException e)
        {
            System.out.println("Timeout Exception Happens");
        }
        catch (Exception e){
        }


        try {
            obj.get();
        }
        catch (Exception e){
        }

        System.out.println("is Done "+ obj.isDone());
        System.out.println("is Canclled " + obj.isCancelled());
    }
}

