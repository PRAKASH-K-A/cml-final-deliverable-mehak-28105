import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class AsyncQueue<T> {
    private BlockingQueue<T> queue = new LinkedBlockingQueue<>();

    public void enqueue(T item) {
        queue.offer(item);
    }

    public T dequeue() throws InterruptedException {
        return queue.take();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}
