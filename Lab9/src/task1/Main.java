package task1;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    private static final int ACCOUNTS = 200;
    private static final int THREADS = 5_000;
    private static final int TRANSFERS = 20;

    /* Якщо потоки не завершилися за цей час, ймовірно, є deadlock. */
    private static final long TIMEOUT_MILLIS = 60_000;

    public static void main(String[] args) throws InterruptedException {
        List<Account> accounts = createAccounts();
        Bank bank = new Bank();

        long before = totalMoney(accounts);
        System.out.println("Рахунків: " + ACCOUNTS + ", потоків: " + THREADS
                + ", переказів у кожному потоці: " + TRANSFERS);
        System.out.println("Сума грошей у банку до переказів: " + before);

        runTransfers(bank, accounts);

        long after = totalMoney(accounts);
        System.out.println("Сума грошей у банку після переказів: " + after);
        System.out.println(before == after ? "Сума не змінилася." : "Помилка: сума змінилася!");
        System.out.println("Рахунків з від'ємною сумою: " + countNegative(accounts));
    }

    private static List<Account> createAccounts() {
        List<Account> accounts = new ArrayList<>();
        for (int i = 0; i < ACCOUNTS; i++) {
            accounts.add(new Account(i, ThreadLocalRandom.current().nextInt(1_000, 10_001)));
        }
        return accounts;
    }

    private static void runTransfers(Bank bank, List<Account> accounts) throws InterruptedException {
        CountDownLatch go = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < THREADS; i++) {
            Thread thread = new Thread(new RandomTransfers(bank, accounts, go));
            threads.add(thread);
            thread.start();
        }
        go.countDown();

        long deadline = System.currentTimeMillis() + TIMEOUT_MILLIS;
        for (Thread thread : threads) {
            thread.join(Math.max(1, deadline - System.currentTimeMillis()));
            if (thread.isAlive()) {
                System.out.println("Потоки не завершилися за " + TIMEOUT_MILLIS / 1000
                        + " с: ймовірний deadlock.");
                System.exit(1);
            }
        }
    }

    private static long totalMoney(List<Account> accounts) {
        long sum = 0;
        for (Account account : accounts) {
            sum += account.getMoney();
        }
        return sum;
    }

    private static int countNegative(List<Account> accounts) {
        int count = 0;
        for (Account account : accounts) {
            if (account.getMoney() < 0) {
                count++;
            }
        }
        return count;
    }

    /* Робить кілька переказів між випадковими рахунками. */
    private static class RandomTransfers implements Runnable {
        private final Bank bank;
        private final List<Account> accounts;
        private final CountDownLatch go;

        RandomTransfers(Bank bank, List<Account> accounts, CountDownLatch go) {
            this.bank = bank;
            this.accounts = accounts;
            this.go = go;
        }

        @Override
        public void run() {
            try {
                go.await();
            } catch (InterruptedException e) {
                return;
            }
            ThreadLocalRandom random = ThreadLocalRandom.current();
            for (int i = 0; i < TRANSFERS; i++) {
                Account from = accounts.get(random.nextInt(ACCOUNTS));
                Account to = accounts.get(random.nextInt(ACCOUNTS));
                bank.transfer(from, to, random.nextInt(1, 2_001));
            }
        }
    }
}
