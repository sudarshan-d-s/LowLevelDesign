package producerconsumer;

import java.util.ArrayDeque;
import java.util.Deque;

public class SharedBuffer<T> {

    private final Deque<T> queue;
    private final int capacity;
    private final Object lock = new Object();

    public SharedBuffer(int capacity){
        this.capacity = capacity;
        this.queue = new ArrayDeque<>(capacity);
    }

    public void produce(T t) throws InterruptedException {
        synchronized (lock){
            while(queue.size() == capacity){
                lock.wait();
            }
            queue.add(t);
            System.out.println(Thread.currentThread().getName() + " Produced : "+t);
            lock.notifyAll();
        }
    }

    public T consume() throws InterruptedException {
        synchronized (lock){
            while(queue.isEmpty()){
                lock.wait();
            }
            T t = queue.poll();
            System.out.println(Thread.currentThread().getName() + " Consumed : "+t);
            lock.notifyAll();
            return t;
        }
    }

}
