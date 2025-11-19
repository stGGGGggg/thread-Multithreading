class Buffer {
    private int data;
    private boolean hasData = false;

    public synchronized void put(int value) {
        while (hasData) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        data = value;
        hasData = true;
        System.out.println("Produced: " + value);

        notify();
    }

    public synchronized int get() {
        while (!hasData) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        int value = data;
        hasData = false;
        System.out.println("Consumed: " + value);

        notify();
        return value;
    }
}


class Producer extends Thread {
    private Buffer buffer;

    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.put(i);
            try { Thread.sleep(200); } catch (Exception ignored) {}
        }
    }
}


class Consumer extends Thread {
    private Buffer buffer;

    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            buffer.get();
            try { Thread.sleep(300); } catch (Exception ignored) {}
        }
    }
}

public class multithreading2 {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.start();
        consumer.start();
    }
}
