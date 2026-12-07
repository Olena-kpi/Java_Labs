package simple;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            while (true) {
                System.out.print("Введіть натуральне число n від 1 до " + SuperPrimeCounter.MAX + " (0 - вихід): ");
                String text = scanner.nextLine().trim();
                int n;
                try {
                    n = Integer.parseInt(text);
                } catch (NumberFormatException e) {
                    System.out.println("Помилка: потрібне ціле число.");
                    continue;
                }
                if (n == 0) {
                    return;
                }
                try {
                    int[] superPrimes = SuperPrimeCounter.findAll(n);
                    System.out.println("Надпростих чисел від 1 до " + n + ": " + superPrimes.length);
                    System.out.println(Arrays.toString(superPrimes));
                } catch (IllegalArgumentException e) {
                    System.out.println("Помилка: " + e.getMessage() + ".");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("Введення завершено.");
        }
    }
}
