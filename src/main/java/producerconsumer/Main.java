package producerconsumer;

public class Main {

    public static void main(String[] args) {
        SharedBuffer<Integer> buffer = new SharedBuffer<>(5);
        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        Thread pT = new Thread(producer);
        Thread cT = new Thread(consumer);
        Thread shoutDownThread = new Thread(() -> {
            try {
                Thread.sleep(25000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            producer.stop();
            consumer.stop();
        });
        pT.start();
        cT.start();
        //shoutDownThread.start();
    }
}
