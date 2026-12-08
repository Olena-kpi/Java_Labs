package task2;

public class Main {

    private static final int CAPACITY = 10;
    private static final int MESSAGES_TO_PRINT = 100;

    public static void main(String[] args) throws InterruptedException {
        CyclicBuffer<String> generated = new CyclicBuffer<>(CAPACITY);
        CyclicBuffer<String> translated = new CyclicBuffer<>(CAPACITY);

        for (int number = 1; number <= 5; number++) {
            startDaemon("Генератор " + number, new Generator(number, generated));
        }
        for (int number = 6; number <= 7; number++) {
            startDaemon("Перекладач " + number, new Translator(number, generated, translated));
        }

        for (int i = 0; i < MESSAGES_TO_PRINT; i++) {
            System.out.println(translated.pull());
        }
    }

    /* Потоки-демони завершуються разом з програмою. */
    private static void startDaemon(String name, Runnable task) {
        Thread thread = new Thread(task, name);
        thread.setDaemon(true);
        thread.start();
    }

    private static class Generator implements Runnable {
        private final int number;
        private final CyclicBuffer<String> output;

        Generator(int number, CyclicBuffer<String> output) {
            this.number = number;
            this.output = output;
        }

        @Override
        public void run() {
            try {
                for (int message = 1; ; message++) {
                    output.push("Потік № " + number + " згенерував повідомлення " + message);
                }
            } catch (InterruptedException e) {
                /* потік зупинено */
            }
        }
    }

    private static class Translator implements Runnable {
        private final int number;
        private final CyclicBuffer<String> input;
        private final CyclicBuffer<String> output;

        Translator(int number, CyclicBuffer<String> input, CyclicBuffer<String> output) {
            this.number = number;
            this.input = input;
            this.output = output;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    String message = input.pull();
                    output.push("Потік № " + number + " переклав повідомлення (" + message + ")");
                }
            } catch (InterruptedException e) {
                /* потік зупинено */
            }
        }
    }
}
