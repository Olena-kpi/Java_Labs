package simple;

import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;
import java.util.stream.IntStream;

public class SuperPrimeCounter {

    public static final int MAX = 1000;

    /* Просте число: більше 1 і не ділиться ні на яке число від 2 до свого кореня. */
    private static final IntPredicate isPrime = number -> number > 1
            && IntStream.rangeClosed(2, (int) Math.sqrt(number)).noneMatch(divisor -> number % divisor == 0);

    /* Число з цифрами у зворотному порядку: 107 -> 701. */
    private static final IntUnaryOperator reverse = number ->
            Integer.parseInt(new StringBuilder(String.valueOf(number)).reverse().toString());

    /* Надпросте число: просте, і обернене до нього теж просте. */
    private static final IntPredicate isSuperPrime = number ->
            isPrime.test(number) && isPrime.test(reverse.applyAsInt(number));

    /* Усі надпрості числа від 1 до n. Для n поза межами 1..1000 кидає IllegalArgumentException. */
    public static int[] findAll(int n) {
        if (n < 1 || n > MAX) {
            throw new IllegalArgumentException("число має бути від 1 до " + MAX);
        }
        return IntStream.rangeClosed(1, n).filter(isSuperPrime).toArray();
    }

    /* Кількість надпростих чисел від 1 до n. */
    public static int count(int n) {
        return findAll(n).length;
    }
}
