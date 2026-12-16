package concurrency.producerconsumer;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

    private Queue<Integer> SharedBuffer;
    private int bufferSize;

    public SharedResource(int bufferSize)
    {
        SharedBuffer = new LinkedList<>();
        this.bufferSize = bufferSize;
    }

    public synchronized void addItem(Integer item) throws Exception{
        System.out.println("add Item method inkoed" + Thread.currentThread().getName());

        while(SharedBuffer.size() == bufferSize)
        {
            System.out.println("Buffer is full, Producer is Waiting for Consumer");
            wait();
        }

        SharedBuffer.add(item);
        System.out.println("add Item to buffer" + Thread.currentThread().getName());
        notify();
    }

    public synchronized int consumeItem() throws Exception{
        System.out.println("consume Item method inkoed" + Thread.currentThread().getName());

        while(SharedBuffer.size() == 0)
        {
            System.out.println("Buffer is empty, Consumer is Waiting for producer");
            wait();
        }
        Integer item = SharedBuffer.remove();
        System.out.println("consume Item from buffer "+item + Thread.currentThread().getName());
        notify();
        return item;
    }
}
