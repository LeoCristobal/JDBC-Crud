package dao;

import model.Student;

import java.sql.*;

public class StudentDAO {
    private static final String URL = "jdbc:postgresql://localhost:5432/Leo";
    private static final String USER = "postgres";
    private static final String PASS = "leo";
    private static final String sql = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";
    static PreparedStatement ps;

    static Connection connection;

    static {
        try {
            connection = DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void addStudent(Student student) {
        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getCourse());
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student has been added successfully");
            }
        } catch (SQLException e) {
            System.out.println("Failed to add student.");
            e.printStackTrace();
        }
    }

    public static void show() {
        try {
            ps = connection.prepareStatement("SELECT * FROM students");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("Name   : " + rs.getString("name"));
                System.out.println("Age    : " + rs.getInt("age"));
                System.out.println("Course : " + rs.getString("course"));
                System.out.println();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void findStudentById(int id) {
        try {
            ps = connection.prepareStatement("SELECT * FROM students WHERE id = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            rs.next();

            System.out.println("Name   : " + rs.getString("name"));
            System.out.println("Age    : " + rs.getInt("age"));
            System.out.println("Course : " + rs.getString("course"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(int id, Student student) {
        String query = "UPDATE students SET name = ?, age = ?, course = ? WHERE id = ?";
        try {
            ps = connection.prepareStatement(query);
            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getCourse());
            ps.setInt(4, id);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Student has been updated successfully");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Failed to update student.");
        }
    }

    public static void deleteStudent(int id) {
        try {
            ps = connection.prepareStatement("DELETE FROM students WHERE id = ?");
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student has been deleted successfully");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Failed to delete student.");
        }
    }
}
