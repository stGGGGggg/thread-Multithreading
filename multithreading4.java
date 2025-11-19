import java.util.concurrent.Semaphore;

class Workerr extends Thread {
    private Semaphore semaphore;
    private int id;

    public Workerr(Semaphore semaphore, int id) {
        this.semaphore = semaphore;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            System.out.println("Thread " + id + " waiting for permit...");

            semaphore.acquire();
            System.out.println("Thread " + id + " acquired permit!");

            System.out.println("Thread " + id + " is working...");
            Thread.sleep(1000);

            System.out.println("Thread " + id + " releasing permit...");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            semaphore.release();
        }
    }
}

public class multithreading4 {
    public static void main(String[] args) {
        Semaphore semaphore = new Semaphore(2);

        for (int i = 1; i <= 5; i++) {
            new Workerr(semaphore, i).start();
        }
    }
}
