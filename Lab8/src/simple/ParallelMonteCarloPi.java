package simple;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.SplittableRandom;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ParallelMonteCarloPi {

    private static final long ITERATIONS = 1_000_000_000L;

    /* Початкове значення головного генератора: від нього відгалужуються генератори
        потоків, тому для однакових аргументів результат завжди однаковий. */
    private static final long SEED = 2026;

    public static void main(String[] args) throws Exception {
        int threads = readThreads(args);

        long start = System.nanoTime();
        long hits = countHits(threads);
        double time = (System.nanoTime() - start) / 1_000_000.0;

        System.out.printf(Locale.US, "PI is %.5f%n", 4.0 * hits / ITERATIONS);
        System.out.println("THREADS " + threads);
        System.out.printf(Locale.US, "ITERATIONS %,d%n", ITERATIONS);
        System.out.printf(Locale.US, "TIME %.2fms%n", time);
    }

    /* Бере кількість потоків з аргументу програми. Якщо аргумент некоректний,
        виводить повідомлення й завершує програму. */
    private static int readThreads(String[] args) {
        if (args.length != 1) {
            System.err.println("Потрібен один аргумент: кількість потоків.");
            System.exit(1);
        }
        try {
            int threads = Integer.parseInt(args[0]);
            if (threads > 0) {
                return threads;
            }
        } catch (NumberFormatException e) {
            // повідомлення виводиться нижче
        }
        System.err.println("Кількість потоків має бути додатним цілим числом.");
        System.exit(1);
        return 0;
    }

    /* Ділить усі точки між потоками, запускає їх у пулі й повертає,
        скільки точок потрапило в коло. */
    private static long countHits(int threads) throws Exception {
        SplittableRandom seeds = new SplittableRandom(SEED);
        long chunk = (ITERATIONS + threads - 1) / threads;
        long left = ITERATIONS;

        List<Callable<Long>> tasks = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            long points = Math.min(chunk, left);
            left -= points;
            SplittableRandom random = seeds.split();
            tasks.add(() -> throwPoints(points, random));
        }

        ExecutorService pool = Executors.newFixedThreadPool(threads);
        long hits = 0;
        for (Future<Long> part : pool.invokeAll(tasks)) {
            hits += part.get();
        }
        pool.shutdown();
        return hits;
    }

    /* Кидає points випадкових точок в одиничний квадрат і рахує ті,
        відстань від яких до (0, 0) не більша за 1. */
    private static long throwPoints(long points, SplittableRandom random) {
        long hits = 0;
        for (long i = 0; i < points; i++) {
            double x = random.nextDouble();
            double y = random.nextDouble();
            if (x * x + y * y <= 1.0) {
                hits++;
            }
        }
        return hits;
    }
}
