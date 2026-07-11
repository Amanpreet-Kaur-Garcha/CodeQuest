package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/codequest";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "your_mysql_password";

    public static Connection getConnection() {

        try {

            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            System.out.println("Database Connected Successfully!");

            return connection;

        } catch (SQLException e) {

            System.out.println("Failed to connect to Database.");

            e.printStackTrace();

            return null;
        }
    }
}