import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class thread6 {

    // Класс-поток, который сканирует один сайт
    static class WebScannerThread extends Thread {
        private String url;

        public WebScannerThread(String url) {
            this.url = url;
        }

        @Override
        public void run() {
            try {
                System.out.println("Сканирую: " + url);

                URL site = new URL(url);
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(site.openStream())
                );

                StringBuilder content = new StringBuilder();
                String line;

                // читаем только первые ~20 строк, чтобы не перегружать
                int count = 0;
                while ((line = reader.readLine()) != null && count < 20) {
                    content.append(line).append("\n");
                    count++;
                }

                reader.close();

                System.out.println("=== Результат: " + url + " ===");
                System.out.println(content);
                System.out.println("=================================\n");

            } catch (Exception e) {
                System.out.println("Ошибка при сканировании " + url + ": " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {

        String[] urls = {
                "https://example.com",
                "https://www.google.com",
                "https://www.wikipedia.org",
                "https://openai.com"
        };

        // создаём и запускаем потоки
        for (String url : urls) {
            new WebScannerThread(url).start();
        }
    }
}
