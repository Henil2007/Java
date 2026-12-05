package jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EmployeeConnection {
    private static final String URLNAME = "jdbc:mysql://localhost:3306/java_project";
    private static final String DRIVERCLASS = "com.mysql.cj.jdbc.Driver";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    public static Connection getConnection() {
        Connection conn = null;

        try {
            Class.forName(DRIVERCLASS);

            conn = DriverManager.getConnection(URLNAME,USERNAME,PASSWORD);

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if (conn != null) {
            System.out.println("DB connected : " + conn);
        }
        else {
            System.out.println("DB not connected : " + conn);
        }

        return conn;
    }

    public static void main(String[] args) {
        Connection conn = EmployeeConnection.getConnection();
    }
}
