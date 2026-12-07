package middle;

import java.util.concurrent.RecursiveTask;

/* Сума елементів масиву [from...to). */
public class RangeSumTask extends RecursiveTask<Long> {

    /* Підмасиви з меншою кількістю елементів сумуються без поділу. */
    private static final int THRESHOLD = 20;

    private final int[] numbers;
    private final int from;
    private final int to;

    public RangeSumTask(int[] numbers, int from, int to) {
        this.numbers = numbers;
        this.from = from;
        this.to = to;
    }

    @Override
    protected Long compute() {
        if (to - from < THRESHOLD) {
            long sum = 0;
            for (int i = from; i < to; i++) {
                sum += numbers[i];
            }
            return sum;
        }
        int middle = (from + to) / 2;
        RangeSumTask left = new RangeSumTask(numbers, from, middle);
        RangeSumTask right = new RangeSumTask(numbers, middle, to);
        left.fork();
        long rightSum = right.compute();
        return left.join() + rightSum;
    }
}
