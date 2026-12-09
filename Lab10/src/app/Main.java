package app;

import util.ConsoleInput;

import java.io.IOException;
import java.nio.charset.CharacterCodingException;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {

    private static final Logger LOG = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        Scanner scanner = ConsoleInput.open();
        LOG.info("Програму запущено");
        while (true) {
            printMenu();
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();
            if (choice.equals("0")) {
                break;
            }
            switch (choice) {
                case "1" -> convertFile(scanner, true);
                case "2" -> convertFile(scanner, false);
                case "3" -> chooseLanguage(scanner);
                default -> {
                    LOG.warn("Невірний пункт меню: " + choice);
                    System.out.println(Messages.get("error.menu"));
                }
            }
        }
        LOG.info("Програму завершено");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println(Messages.get("menu.title"));
        System.out.println("1. " + Messages.get("menu.encrypt"));
        System.out.println("2. " + Messages.get("menu.decrypt"));
        System.out.println("3. " + Messages.get("menu.language"));
        System.out.println("0. " + Messages.get("menu.exit"));
        System.out.print(Messages.get("prompt.choice"));
    }

    private static void convertFile(Scanner scanner, boolean encrypt) {
        System.out.print(Messages.get("prompt.source"));
        String source = scanner.nextLine().trim();
        System.out.print(Messages.get("prompt.target"));
        String target = scanner.nextLine().trim();
        if (source.isEmpty() || target.isEmpty()) {
            LOG.warn("Шлях до файлу порожній");
            System.out.println(Messages.get("error.empty"));
            return;
        }
        char key = readKey(scanner);

        try {
            TextFileCipher cipher = new TextFileCipher();
            if (encrypt) {
                cipher.encryptFile(Path.of(source), Path.of(target), key);
            } else {
                cipher.decryptFile(Path.of(source), Path.of(target), key);
            }
            System.out.println(Messages.get("message.done", target));
        } catch (NoSuchFileException e) {
            LOG.warn("Файл не знайдено: " + e.getFile());
            System.out.println(Messages.get("error.nofile", e.getFile()));
        } catch (CharacterCodingException e) {
            LOG.warn("Файл не в кодуванні UTF-8: " + source);
            System.out.println(Messages.get("error.encoding"));
        } catch (IOException | InvalidPathException e) {
            LOG.error("Помилка роботи з файлом: " + e.getMessage());
            System.out.println(Messages.get("error.io", e.getMessage()));
        }
    }

    /* Запитує ключ, доки не буде введено один символ. */
    private static char readKey(Scanner scanner) {
        while (true) {
            System.out.print(Messages.get("prompt.key"));
            String text = scanner.nextLine();
            if (text.length() == 1 && !Character.isSurrogate(text.charAt(0))) {
                return text.charAt(0);
            }
            LOG.warn("Некоректний ключ: \"" + text + "\"");
            System.out.println(Messages.get("error.key"));
        }
    }

    private static void chooseLanguage(Scanner scanner) {
        System.out.println("1. Українська");
        System.out.println("2. English");
        System.out.print(Messages.get("prompt.choice"));
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1" -> Messages.setLanguage("uk");
            case "2" -> Messages.setLanguage("en");
            default -> {
                LOG.warn("Невірний вибір мови: " + choice);
                System.out.println(Messages.get("error.menu"));
                return;
            }
        }
        LOG.info("Мову змінено, пункт " + choice);
    }
}
