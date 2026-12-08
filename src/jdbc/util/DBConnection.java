package jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URLNAME = "jdbc:mysql://localhost:3306/java_project";
    private static final String DRIVERCLASS = "com.mysql.cj.jdbc.Driver";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "root";

    private static Connection conn = null;

    private DBConnection() {

    }

    public static Connection getDBInstance() {
        if (conn == null) {
            conn = getConnection();
        }
        return conn;
    }

    // 2. Create getConnection method

    private static Connection getConnection() {
        Connection conn = null;

        try {
            // 3. Load Driver class
            Class.forName(DRIVERCLASS); // It is optional

            // 4. Pass credentials into driverManager's getConnection method
            conn = DriverManager.getConnection(URLNAME,USERNAME,PASSWORD);

        }catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();;
        }
        return conn;
    }

    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

        // 5. validate conn object
        if (conn != null) {
            System.out.println("DB connected : " + conn);
        }
        else {
            System.out.println("DB not connected : " + conn);
        }
    }
}
