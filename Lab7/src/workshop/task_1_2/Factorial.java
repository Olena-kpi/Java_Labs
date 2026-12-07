package workshop.task_1_2;

import java.util.stream.LongStream;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Factorial {


    /* Обчислює факторіал без рекурсії. Для від'ємного числа кидається IllegalArgumentException,
        а якщо результат не вміщається в long, - ArithmeticException. */
    public static long factorial(long i) {
        if (i < 0) {
            throw new IllegalArgumentException("Факторіал визначено для невід'ємних чисел: " + i);
        }
        return LongStream.rangeClosed(1, i).reduce(1, Math::multiplyExact);
    }
}
