package jdbc.dao;

import jdbc.bean.StudentBean;
import jdbc.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentDaoPrepare {

    public int insertStudent(StudentBean sbean) {
        String isnertQuery = "insert into student (name,std,marks) values (?,?,?)";

        Connection conn = DBConnection.getDBInstance();
        PreparedStatement pstmt = null;
        int rowsAffected = 0;

        if (conn != null) {
            try {
                pstmt = conn.prepareStatement(isnertQuery);

                pstmt.setString(1, sbean.getName());
                pstmt.setInt(2,sbean.getStd());
                pstmt.setInt(3,sbean.getMarks());

                rowsAffected = pstmt.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return rowsAffected;
    }

    public int updateStudent(StudentBean sbean , int rno) {
        String updateQuery = "update student set name = ? , std = ? , marks = ? where rno = " + rno;

        Connection conn = DBConnection.getDBInstance();
        PreparedStatement pstmt = null;
        int rowsAffected = 0;

        if (conn!=null) {
            try {
                pstmt = conn.prepareStatement(updateQuery);

                pstmt.setString(1,sbean.getName());
                pstmt.setInt(2,sbean.getStd());
                pstmt.setInt(3,sbean.getMarks());

                rowsAffected = pstmt.executeUpdate();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return rowsAffected;
    }

    public int deleteStudent(int rno) {
        String deleteQuery = "delete from student where rno = ?";

        Connection conn = DBConnection.getDBInstance();
        PreparedStatement pstmt = null;
        int rowsAffected = 0;

        if (conn != null) {
            try {
                pstmt = conn.prepareStatement(deleteQuery);

                pstmt.setInt(1,rno);

                rowsAffected = pstmt.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return rowsAffected;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter roll no you want to delete : ");
        int rno = sc.nextInt();

        StudentDaoPrepare studentDao = new StudentDaoPrepare();

        int rowsAffected = studentDao.deleteStudent(rno);

        if (rowsAffected > 0) {
            System.out.println("deleted rows = " + rowsAffected);
        }
        else {
            System.out.println("No rows deleted.");
        }

/*
        -------------- Update query ----------------------
        System.out.println("Enter roll no you want to update details : ");
        int rno = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter name : ");
        String name = sc.nextLine();

        System.out.println("Enter standard : ");
        int std = sc.nextInt();

        System.out.println("Enter marks : ");
        int marks = sc.nextInt();

        StudentBean sbean = new StudentBean(name,std,marks);

        StudentDaoPrepare studentDao = new StudentDaoPrepare();

        int rowsAffected = studentDao.updateStudent(sbean,rno);

        if (rowsAffected > 0) {
            System.out.println("Student record successfully inserted : " + rowsAffected);
        }
        else {
            System.out.println("Student record not inserted : " + rowsAffected);
        }
        ------------ INSERTION SQL QUERY-------------
        System.out.println("Enter name : ");
        String name = sc.nextLine();

        System.out.println("Enter standard : ");
        int std = sc.nextInt();

        System.out.println("Enter marks : ");
        int marks = sc.nextInt();

        StudentBean sbean = new StudentBean(name,std,marks);

        StudentDaoPrepare studentDao = new StudentDaoPrepare();

        int affectedRows = studentDao.insertStudent(sbean);

        if (affectedRows > 0) {
            System.out.println("Student record successfully inserted : " + affectedRows);
        }
        else {
            System.out.println("Student record not inserted : " + affectedRows);
        }
*/
    }
}
