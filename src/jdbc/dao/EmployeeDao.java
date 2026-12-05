package jdbc.dao;

import jdbc.util.EmployeeConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeDao {

    Statement stmt = null;

    public int insertEmployee(String name , String department , int salary) {

        String insertQuery = "insert into employees(name , department, salary) values('"+name+"','"+department+","+salary+")";

        Connection conn = EmployeeConnection.getConnection();

        int affectedRows = 0;

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                affectedRows = stmt.executeUpdate(insertQuery);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("employeedao -- insertEmployee -- DB not connected");
        }

        return affectedRows;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDao employeeDao = new EmployeeDao();

        System.out.println("Enter name : ");
        String name = sc.nextLine();

        System.out.println("Enter department : ");
        String dept = sc.nextLine();

        System.out.println("Enter salary : ");
        int salary = sc.nextInt();

        int affectedRows = employeeDao.insertEmployee(name,dept,salary);

        if (affectedRows > 0) {
            System.out.println("Affected rows = " + affectedRows);
        }
        else {
            System.out.println("rows added = " + affectedRows);
        }
    }
}
