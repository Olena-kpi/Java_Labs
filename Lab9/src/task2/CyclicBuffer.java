package task2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* Потокобезпечний кільцевий буфер: список, замкнений у кільце. */
public class CyclicBuffer<E> {

    private static class Cell<E> {
        E item;
        Cell<E> following;
    }

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition hasData = lock.newCondition();
    private final Condition hasSpace = lock.newCondition();

    private Cell<E> readPoint;
    private Cell<E> writePoint;

    public CyclicBuffer(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("місткість має бути не менша за 1");
        }
        /* Одна комірка завжди вільна: так відрізняємо повний буфер від порожнього. */
        List<Cell<E>> cells = new ArrayList<>();
        for (int i = 0; i <= capacity; i++) {
            cells.add(new Cell<>());
        }
        for (int i = 0; i <= capacity; i++) {
            cells.get(i).following = cells.get((i + 1) % cells.size());
        }
        readPoint = cells.get(0);
        writePoint = cells.get(0);
    }

    /* Якщо буфер повний, чекає. */
    public void push(E value) throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (writePoint.following == readPoint) {
                hasSpace.await();
            }
            writePoint.item = value;
            writePoint = writePoint.following;
            hasData.signal();
        } finally {
            lock.unlock();
        }
    }

    /* Якщо буфер порожній, чекає. */
    public E pull() throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (readPoint == writePoint) {
                hasData.await();
            }
            E value = readPoint.item;
            readPoint.item = null;
            readPoint = readPoint.following;
            hasSpace.signal();
            return value;
        } finally {
            lock.unlock();
        }
    }
}
