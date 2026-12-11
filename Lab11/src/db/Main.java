package db;

import util.ConsoleInput;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.MissingResourceException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = ConsoleInput.open();
        try (Connection connection = new ConnectionProvider().getConnection()) {
            System.out.println("З'єднання з базою даних встановлено.");
            CompanyQueries queries = new CompanyQueries(connection);
            boolean work = true;
            while (work) {
                printMenu();
                if (!scanner.hasNextLine()) {
                    break;
                }
                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> printEmployees(queries.getAllEmployees());
                        case "2" -> printTasks(queries.getAllTasks());
                        case "3" -> {
                            int department = readNumber(scanner, "Номер відділу: ");
                            printEmployees(queries.getEmployeesOfDepartment(department));
                        }
                        case "4" -> addTask(scanner, queries);
                        case "5" -> {
                            int employee = readNumber(scanner, "Номер співробітника: ");
                            printTasks(queries.getTasksOfEmployee(employee));
                        }
                        case "6" -> {
                            int employee = readNumber(scanner, "Номер співробітника: ");
                            System.out.println(queries.deleteEmployee(employee)
                                    ? "Співробітника видалено." : "Такого співробітника немає.");
                        }
                        case "0" -> work = false;
                        default -> System.out.println("Помилка: такого пункту немає.");
                    }
                } catch (SQLException e) {
                    System.out.println("Помилка запиту до бази даних: " + e.getMessage());
                }
            }
        } catch (MissingResourceException e) {
            System.out.println("Помилка файлу database.properties: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Не вдалося з'єднатися з базою даних: " + e.getMessage());
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("--- МЕНЮ ---");
        System.out.println("1. Усі співробітники");
        System.out.println("2. Усі завдання");
        System.out.println("3. Співробітники відділу");
        System.out.println("4. Додати завдання співробітнику");
        System.out.println("5. Завдання співробітника");
        System.out.println("6. Видалити співробітника");
        System.out.println("0. Вихід");
        System.out.print("Ваш вибір: ");
    }

    private static void addTask(Scanner scanner, CompanyQueries queries) throws SQLException {
        int employee = readNumber(scanner, "Номер співробітника: ");
        System.out.print("Опис завдання (до 50 символів): ");
        String description = scanner.nextLine().trim();
        if (description.isEmpty() || description.length() > 50) {
            System.out.println("Помилка: опис має містити від 1 до 50 символів.");
            return;
        }
        System.out.println(queries.addTask(description, employee)
                ? "Завдання додано." : "Такого співробітника немає.");
    }

    /* Запитує ціле число, доки не буде введено коректне. */
    private static int readNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: \"" + line + "\" не є цілим числом.");
            }
        }
    }

    private static void printEmployees(List<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("Співробітників не знайдено.");
            return;
        }
        for (Employee e : employees) {
            String job = e.jobTitle() == null ? "посада не вказана" : e.jobTitle();
            System.out.printf("%d. %s %s, %s, відділ %d%n", e.id(), e.lastName(), e.firstName(), job, e.departmentId());
        }
    }

    private static void printTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Завдань не знайдено.");
            return;
        }
        for (Task t : tasks) {
            System.out.printf("%d. %s (співробітник %d)%n", t.id(), t.description(), t.employeeId());
        }
    }
}
