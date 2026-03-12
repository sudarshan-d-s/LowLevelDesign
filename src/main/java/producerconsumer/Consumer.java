package producerconsumer;

public class Consumer implements Runnable{

    private volatile boolean isRunning = true;
    private final SharedBuffer<Integer> sharedBuffer;
    private int i = 0;

    public Consumer(SharedBuffer<Integer> sharedBuffer){
        this.sharedBuffer = sharedBuffer;
    }

    @Override
    public void run() {
        while(isRunning){
            try{
                Integer n = sharedBuffer.consume();
                Thread.sleep(10000);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }

        if(Thread.currentThread().isInterrupted()){
            System.out.println("Consumer was interrupted..");
        } else {
            System.out.println("The consumer was shutdown gracefully by setting isRunning to false..");
        }
        cleanup();
    }

    public void stop(){
        isRunning = false;
    }

    private void cleanup(){
        //cleanup
    }
}
