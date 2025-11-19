import java.util.concurrent.locks.ReentrantLock;

class SharedCounter {
    private int value = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void increment() {
        lock.lock(); // захват блокировки
        try {
            value++;
            System.out.println(Thread.currentThread().getName() +
                    " incremented value to " + value);
        } finally {
            lock.unlock(); // обязательно освобождать!
        }
    }

    public int getValue() {
        return value;
    }
}

class Worker extends Thread {
    private SharedCounter counter;

    public Worker(SharedCounter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 500; i++) {
            counter.increment();
            try { Thread.sleep(2); } catch (Exception ignored) {}
        }
    }
}

public class multithreading3 {
    public static void main(String[] args) {

        SharedCounter counter = new SharedCounter();

        Thread t1 = new Worker(counter);
        Thread t2 = new Worker(counter);
        Thread t3 = new Worker(counter);

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final value: " + counter.getValue());
    }
}
