
package com.example;

import java.sql.*;

public class StudentManagemnt {

    private static final String URL ="jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void createStudent(Students student) {

        String sql = "INSERT INTO students (name, email, age) VALUES (?, ?, ?)";

        try (
                Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student registered successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Registration failed!");
            e.printStackTrace();
        }
    }

    public void getAllStudents() {

        String sql = "SELECT * FROM students";

        try (
                Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                Students student = new Students();

                student.setId(rs.getLong("id"));
                student.setName(rs.getString("name"));
                student.setEmail(rs.getString("email"));
                student.setAge(rs.getInt("age"));

                System.out.println(student);
            }

            if (!found) {
                System.out.println("No students registered yet.");
            }

        } catch (SQLException e) {
            System.out.println("Unable to fetch students!");
            e.printStackTrace();
        }
    }

    public void getStudentById(long id) {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (
                Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Students student = new Students();

                    student.setId(rs.getLong("id"));
                    student.setName(rs.getString("name"));
                    student.setEmail(rs.getString("email"));
                    student.setAge(rs.getInt("age"));

                    System.out.println(student);

                } else {
                    System.out.println("Student not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search failed!");
            e.printStackTrace();
        }
    }

    public void updateStudent(long id, Students student) {

        String sql = "UPDATE students SET name=?, email=?, age=? WHERE id=?";

        try (
                Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setLong(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            System.out.println("Update failed!");
            e.printStackTrace();
        }
    }

    public void deleteStudent(long id) {

        String sql = "DELETE FROM students WHERE id=?";

        try (
                Connection connection = getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setLong(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }

        } catch (SQLException e) {
            System.out.println("Deletion failed!");
            e.printStackTrace();
        }
    }
}




