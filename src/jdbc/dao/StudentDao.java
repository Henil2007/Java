package jdbc.dao;

import jdbc.bean.StudentBean;
import jdbc.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class StudentDao {

    Statement stmt = null;

    public int insertStudent(StudentBean sbean) {
        // 1. Create sql query
        String insertQuery = "INSERT INTO STUDENT(NAME,std,marks) values('"+sbean.getName()+"',"+sbean.getStd()+","+sbean.getMarks()+")";

        // 2. get connection object
        Connection conn = DBConnection.getConnection();

        int rowsAffected = 0;
        // 3. validate connection object

        if (conn != null) {
            // 4. create statement object
            try {
                stmt = conn.createStatement();

                // 5. execute sql query
                rowsAffected = stmt.executeUpdate(insertQuery);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("studentDao -- insertStudent() DB not connected");
        }

        return rowsAffected;
    }
    public void updateStudent() {

    }
    public void deleteStudent() {

    }
    public void getAllRecords() {

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDao studentDao = new StudentDao();

        System.out.println("Enter name : ");
        String name = sc.nextLine();

        System.out.println("Enter standard : ");
        int std = sc.nextInt();

        System.out.println("Enter marks : ");
        int marks = sc.nextInt();

        StudentBean sbean = new StudentBean(name,std,marks);

        int rowsAffected = studentDao.insertStudent(sbean);

        if (rowsAffected > 0) {
            System.out.println("Student record successfully inserted : " + rowsAffected);
        }
        else {
            System.out.println("Student record not inserted : " + rowsAffected);
        }

    }
}
