package concurrency.producerconsumer;

public class Main {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource(3);

        Thread producerThread = new Thread(() -> {
            try
            {
                for(int i = 1; i <=6 ; i++){
                    sharedResource.addItem(i);
                }
            }
            catch(Exception e){
            }
        });

        Thread consumerThread = new Thread(() -> {
            try
            {
                for(int i = 1; i <=6 ; i++){
                    sharedResource.consumeItem();
                }
            }
            catch(Exception e){
            }
        });

        producerThread.start();
        consumerThread.start();
    }
}
