import java.util.concurrent.ConcurrentHashMap;

public class multithreading8 {
    public static void main(String[] args) {

        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

        // Поток для добавления элементов
        Thread writer = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                map.put("Key" + i, i * 10);
                System.out.println(Thread.currentThread().getName() + " added: Key" + i + " -> " + (i*10));
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
            }
        });

        // Поток для чтения элементов
        Thread reader = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                map.forEach((k, v) -> System.out.println(Thread.currentThread().getName() + " sees: " + k + " -> " + v));
                try { Thread.sleep(150); } catch (InterruptedException ignored) {}
            }
        });

        writer.setName("Writer");
        reader.setName("Reader");

        writer.start();
        reader.start();

        try {
            writer.join();
            reader.join();
        } catch (InterruptedException ignored) {}
    }
}
