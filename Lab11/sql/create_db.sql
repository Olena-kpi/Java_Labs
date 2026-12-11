CREATE DATABASE IF NOT EXISTS company CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE company;

DROP TABLE IF EXISTS tasks;
DROP TABLE IF EXISTS employees;
DROP TABLE IF EXISTS departments;

CREATE TABLE departments (
    department_id INTEGER PRIMARY KEY,
    name CHAR(30) NOT NULL,
    phone CHAR(15)
);

CREATE TABLE employees (
    employee_id INTEGER PRIMARY KEY,
    last_name VARCHAR(20) NOT NULL,
    first_name VARCHAR(10) NOT NULL,
    job_title VARCHAR(20),
    department_id INTEGER NOT NULL,
    CONSTRAINT departments_employees_fk FOREIGN KEY (department_id)
        REFERENCES departments (department_id)
);

CREATE TABLE tasks (
    task_id INTEGER AUTO_INCREMENT PRIMARY KEY,
    description VARCHAR(50) NOT NULL,
    employee_id INTEGER NOT NULL,
    CONSTRAINT employees_tasks_fk FOREIGN KEY (employee_id)
        REFERENCES employees (employee_id) ON DELETE CASCADE
);

INSERT INTO departments (department_id, name, phone) VALUES
(1, 'Розробка', '044-111-22-33'),
(2, 'Тестування', '044-222-33-44'),
(3, 'Бухгалтерія', NULL),
(4, 'Дизайн', '044-444-55-66');

INSERT INTO employees (employee_id, last_name, first_name, job_title, department_id) VALUES
(1, 'Шевченко', 'Андрій', 'Java-розробник', 1),
(2, 'Коваленко', 'Ірина', 'Frontend-розробник', 1),
(3, 'Бондаренко', 'Олег', 'Керівник проєкту', 1),
(4, 'Мельник', 'Софія', 'QA-інженер', 2),
(5, 'Ткаченко', 'Максим', 'UI/UX-дизайнер', 4),
(6, 'Кравченко', 'Наталія', 'Головний бухгалтер', 3),
(7, 'Литвин', 'Дмитро', NULL, 2);

INSERT INTO tasks (description, employee_id) VALUES
('Реалізувати вхід у систему', 1),
('Виправити помилку в звіті', 1),
('Написати модуль експорту', 2),
('Провести код-рев''ю', 3),
('Скласти тест-план', 4),
('Розробити макет форми реєстрації', 5),
('Підготувати квартальний звіт', 6),
('Налаштувати тестове середовище', 7);
