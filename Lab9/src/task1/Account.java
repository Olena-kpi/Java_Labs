package task1;

import java.util.concurrent.locks.ReentrantLock;

public class Account {

    private final int number;
    private int money;
    private final ReentrantLock lock = new ReentrantLock();

    public Account(int number, int money) {
        this.number = number;
        this.money = money;
    }

    public int getNumber() {
        return number;
    }

    public int getMoney() {
        return money;
    }

    public void lock() {
        lock.lock();
    }

    public void unlock() {
        lock.unlock();
    }

    public void take(int amount) {
        money -= amount;
    }

    public void put(int amount) {
        money += amount;
    }
}
