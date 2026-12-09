package reflection;

import util.ConsoleInput;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = ConsoleInput.open();

        String literal = "Початковий літерал";
        System.out.println("Рядок-літерал до зміни: " + literal);
        change(literal, "Літерал після зміни");
        System.out.println("Рядок-літерал після зміни: " + literal);
        System.out.println();

        System.out.print("Введіть рядок: ");
        String typed = scanner.nextLine();
        System.out.println("Введений рядок до зміни: " + typed);
        System.out.print("Введіть новий вміст рядка: ");
        change(typed, scanner.nextLine());
        System.out.println("Введений рядок після зміни: " + typed);
    }

    private static void change(String text, String newValue) {
        try {
            StringChanger.change(text, newValue);
        } catch (ReflectiveOperationException | RuntimeException e) {
            System.out.println("Не вдалося змінити рядок: " + e);
            System.out.println("Запустіть програму з параметром --add-opens java.base/java.lang=ALL-UNNAMED");
        }
    }
}
