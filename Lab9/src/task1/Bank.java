package task1;

import java.util.Arrays;
import java.util.Comparator;

public class Bank {

    /* Переказує гроші між рахунками. Рахунки блокуються в порядку номерів,
        щоб не виник deadlock. */
    public void transfer(Account from, Account to, int amount) {
        if (from == to) {
            return;
        }
        Account[] pair = {from, to};
        Arrays.sort(pair, Comparator.comparingInt(Account::getNumber));

        pair[0].lock();
        try {
            pair[1].lock();
            try {
                if (from.getMoney() >= amount) {
                    from.take(amount);
                    to.put(amount);
                }
            } finally {
                pair[1].unlock();
            }
        } finally {
            pair[0].unlock();
        }
    }
}
