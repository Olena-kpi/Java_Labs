package db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompanyQueries {

    private final Connection connection;

    public CompanyQueries(Connection connection) {
        this.connection = connection;
    }

    public List<Employee> getAllEmployees() throws SQLException {
        return findEmployees("SELECT * FROM employees ORDER BY employee_id", null);
    }

    public List<Task> getAllTasks() throws SQLException {
        return findTasks("SELECT * FROM tasks ORDER BY task_id", null);
    }

    public List<Employee> getEmployeesOfDepartment(int departmentId) throws SQLException {
        return findEmployees("SELECT * FROM employees WHERE department_id = ? ORDER BY employee_id", departmentId);
    }

    public List<Task> getTasksOfEmployee(int employeeId) throws SQLException {
        return findTasks("SELECT * FROM tasks WHERE employee_id = ? ORDER BY task_id", employeeId);
    }

    /* Додає завдання співробітнику. Повертає false, якщо такого співробітника немає. */
    public boolean addTask(String description, int employeeId) throws SQLException {
        String sql = "INSERT INTO tasks (description, employee_id) SELECT ?, employee_id FROM employees WHERE employee_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, description);
            statement.setInt(2, employeeId);
            return statement.executeUpdate() > 0;
        }
    }

    /* Видаляє співробітника, його завдання видаляються разом з ним (ON DELETE CASCADE). */
    public boolean deleteEmployee(int employeeId) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("DELETE FROM employees WHERE employee_id = ?")) {
            statement.setInt(1, employeeId);
            return statement.executeUpdate() > 0;
        }
    }

    /* Параметр param може бути null, якщо запит без параметра. */
    private List<Employee> findEmployees(String sql, Integer param) throws SQLException {
        List<Employee> result = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            if (param != null) {
                statement.setInt(1, param);
            }
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    result.add(new Employee(rows.getInt("employee_id"), rows.getString("last_name"),
                            rows.getString("first_name"), rows.getString("job_title"), rows.getInt("department_id")));
                }
            }
        }
        return result;
    }

    private List<Task> findTasks(String sql, Integer param) throws SQLException {
        List<Task> result = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            if (param != null) {
                statement.setInt(1, param);
            }
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    result.add(new Task(rows.getInt("task_id"), rows.getString("description"), rows.getInt("employee_id")));
                }
            }
        }
        return result;
    }
}
