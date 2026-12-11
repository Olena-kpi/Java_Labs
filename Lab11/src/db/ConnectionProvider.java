package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ConnectionProvider {

    private final String url;
    private final String user;
    private final String password;

    /* Читає url, user і password з файлу resources/database.properties. */
    public ConnectionProvider() {
        ResourceBundle resource = ResourceBundle.getBundle("database");
        url = resource.getString("url");
        user = resource.getString("user");
        password = resource.getString("password");
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
