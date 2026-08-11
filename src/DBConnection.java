import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static final String CONFIG_FILE = "config.properties";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        Properties properties = loadProperties();

        String dbUrl = properties.getProperty("db.url");
        String dbUsername = properties.getProperty("db.username");
        String dbPassword = properties.getProperty("db.password");

        if (ValidationUtil.isBlank(dbUrl) || ValidationUtil.isBlank(dbUsername)) {
            throw new SQLException("Database configuration is missing. Please update config.properties.");
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException exception) {
            throw new SQLException("MySQL JDBC Driver not found. Add mysql-connector-j jar to the project.", exception);
        }

        return DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
    }

    private static Properties loadProperties() throws SQLException {
        Properties properties = new Properties();

        try (FileInputStream fileInputStream = new FileInputStream(CONFIG_FILE)) {
            properties.load(fileInputStream);
            return properties;
        } catch (IOException exception) {
            throw new SQLException("Unable to read " + CONFIG_FILE + ". Please create/update it before running.", exception);
        }
    }
}
