import java.util.concurrent.CountDownLatch;

class WorkerTask extends Thread {
    private CountDownLatch startSignal;
    private CountDownLatch doneSignal;

    public WorkerTask(String name, CountDownLatch startSignal, CountDownLatch doneSignal) {
        super(name);
        this.startSignal = startSignal;
        this.doneSignal = doneSignal;
    }

    @Override
    public void run() {
        try {
            startSignal.await(); // ждём общего старта
            System.out.println(getName() + " started working.");

            Thread.sleep(500 + (int)(Math.random() * 1000)); // работа

            System.out.println(getName() + " finished.");
            doneSignal.countDown(); // сообщаем о завершении
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

public class multithreading6 {
    public static void main(String[] args) throws InterruptedException {

        CountDownLatch startSignal = new CountDownLatch(1);
        CountDownLatch doneSignal  = new CountDownLatch(3);

        new WorkerTask("Thread-1", startSignal, doneSignal).start();
        new WorkerTask("Thread-2", startSignal, doneSignal).start();
        new WorkerTask("Thread-3", startSignal, doneSignal).start();

        System.out.println("Main thread preparing...");

        Thread.sleep(1000);
        System.out.println("Main thread gives START signal!");
        startSignal.countDown(); // запускаем все потоки

        doneSignal.await(); // ждём завершения всех
        System.out.println("All threads finished. Main thread continues...");
    }
}
