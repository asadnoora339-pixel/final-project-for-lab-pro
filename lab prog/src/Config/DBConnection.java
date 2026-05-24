package Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection instance;

    private final String URL =
            "jdbc:mysql://localhost:3306/ghads";

    private final String USER = "root";
    private final String PASSWORD = "";

    private Connection connection;

    private DBConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

            System.out.println("Database Connected Successfully");

        } catch (ClassNotFoundException | SQLException e) {

            e.printStackTrace();

        }
    }

    public static DBConnection getInstance() {

        if (instance == null) {

            instance = new DBConnection();

        }

        return instance;
    }

    public Connection getConnection() {

        return connection;

    }
}