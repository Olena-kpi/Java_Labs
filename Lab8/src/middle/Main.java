package middle;

import java.util.Random;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.IntStream;

public class Main {

    private static final int SIZE = 1_000_000;

    public static void main(String[] args) {
        int[] numbers = new int[SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            numbers[i] = random.nextInt(101);
        }
        System.out.println("Створено масив із " + SIZE + " елементів (значення від 0 до 100).");

        ForkJoinPool pool = new ForkJoinPool();
        long sum = pool.invoke(new RangeSumTask(numbers, 0, SIZE));
        pool.shutdown();

        /* для перевірки: сума за допомогою звичайного циклу */
        long check = IntStream.of(numbers).asLongStream().sum();

        System.out.println("Потоків у пулі ForkJoin: " + pool.getParallelism());
        System.out.println("Сума, обчислена за допомогою ForkJoin: " + sum);
        System.out.println("Сума для перевірки (послідовно): " + check);
        System.out.println(sum == check ? "Результати збігаються." : "Помилка: результати різні!");
    }
}
