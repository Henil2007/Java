package jdbc.util;

import java.sql.Connection;

public class TestApp1 {

    public static void main(String[] args) {
        Connection conn1 = DBConnection.getDBInstance();
        Connection conn2 = DBConnection.getDBInstance();
        Connection conn3 = DBConnection.getDBInstance();
        Connection conn4 = DBConnection.getDBInstance();
        Connection conn5 = DBConnection.getDBInstance();
        Connection conn6 = DBConnection.getDBInstance();

        System.out.println("Connection 1 : " + conn1);
        System.out.println("Connection 2 : " + conn2);
        System.out.println("Connection 3 : " + conn3);
        System.out.println("Connection 4 : " + conn4);
        System.out.println("Connection 5 : " + conn5);
        System.out.println("Connection 6 : " + conn6);
    }
}
