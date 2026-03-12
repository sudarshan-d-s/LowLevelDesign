package producerconsumer;

public class Producer implements Runnable{

    private volatile boolean isRunning = true;
    private final SharedBuffer<Integer> sharedBuffer;
    private int i = 0;

    public Producer(SharedBuffer<Integer> sharedBuffer){
        this.sharedBuffer = sharedBuffer;
    }
    @Override
    public void run() {
        while(isRunning){
            try{
                sharedBuffer.produce(i++);
                Thread.sleep(700);
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
                break;
            }
        }

        if(Thread.currentThread().isInterrupted()){
            System.out.println("Producer was interrupted..");
        } else {
            System.out.println("The producer was shutdown gracefully by setting isRunning to false..");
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

