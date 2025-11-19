import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;


class SharedData {
    private int value = 0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();


    public void read() {
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " reads: " + value);
            Thread.sleep(100);
        } catch (InterruptedException ignored) {
        } finally {
            lock.readLock().unlock();
        }
    }


    public void write(int newValue) {
        lock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " writes: " + newValue);
            value = newValue;
            Thread.sleep(150);
        } catch (InterruptedException ignored) {
        } finally {
            lock.writeLock().unlock();
        }
    }
}


class Reader extends Thread {
    private SharedData data;

    public Reader(SharedData data) { this.data = data; }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) data.read();
    }
}


class Writer extends Thread {
    private SharedData data;

    public Writer(SharedData data) { this.data = data; }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) data.write(i * 10);
    }
}


public class multithreading7 {
    public static void main(String[] args) {

        SharedData data = new SharedData();

        Thread r1 = new Reader(data);
        Thread r2 = new Reader(data);
        Thread w1 = new Writer(data);

        r1.setName("Reader-1");
        r2.setName("Reader-2");
        w1.setName("Writer-1");

        r1.start();
        r2.start();
        w1.start();

        try {
            r1.join();
            r2.join();
            w1.join();
        } catch (InterruptedException ignored) {}
    }
}
