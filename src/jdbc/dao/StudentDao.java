package jdbc.dao;

import jdbc.bean.StudentBean;
import jdbc.util.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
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
    public int updateStudent(StudentBean sbean , int rno) {

        int rowsAffected = 0;

        String updateQuery = "update student set name = '"+sbean.getName()+"' , std = "+sbean.getStd()+" , marks = "+sbean.getMarks()+" where rno = " + rno;

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rowsAffected = stmt.executeUpdate(updateQuery);

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }

        return rowsAffected;
    }
    public int deleteStudent(int id) {

        int rowsAffected = 0;

        String deleteQuery = "delete from student where rno = "+ id;

        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rowsAffected = stmt.executeUpdate(deleteQuery);

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }

        return rowsAffected;
    }
    public ArrayList<StudentBean> getAllRecords() {

        String selectQuery = "select * from student";

        Connection conn = DBConnection.getConnection();

        ResultSet rs = null;

        ArrayList<StudentBean> list = new ArrayList<StudentBean>();

        if (conn != null) {
            try {
                stmt = conn.createStatement();

                rs = stmt.executeQuery(selectQuery);

                StudentBean sbean = null;

                while (rs.next()) {
                    int rno = rs.getInt(1);
                    String name = rs.getString(2);
                    int std = rs.getInt(3);
                    int marks = rs.getInt(4);

                    sbean = new StudentBean(rno, name, std, marks);

                    list.add(sbean);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        else {
            System.out.println("DB not connected");
        }

        return list;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDao studentDao = new StudentDao();

        ArrayList<StudentBean> list = studentDao.getAllRecords();

        for (int i = 0; i < list.size(); i++) {
            StudentBean s = list.get(i);

            System.out.println(s.getRon() + " " + s.getName() + " " + s.getStd() + " " + s.getMarks());
        }
/*
        --------------- UPDATE SQL QUERY --------------------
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

        int rowsAffected = studentDao.updateStudent(sbean,rno);

        if (rowsAffected > 0) {
            System.out.println("Student record successfully inserted : " + rowsAffected);
        }
        else {
            System.out.println("Student record not inserted : " + rowsAffected);
        }

        ------------- DELETETION SQL QUERY----------------
        System.out.println("Enter roll no you want to delete : ");
        int rno = sc.nextInt();

        int rowsAffected = studentDao.deleteStudent(rno);

        if (rowsAffected > 0) {
            System.out.println("deleted rows = " + rowsAffected);
        }
        else {
            System.out.println("No rows deleted.");
        }


        ------------- INSERTION OF SQL QUERY---------------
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
         */

    }
}
