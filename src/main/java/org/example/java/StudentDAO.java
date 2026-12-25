package org.example.java;
import org.example.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    public void addStudent(
            String name,
            String email,
            int age,
            String city) {

        String sql = "INSERT INTO students " +
                "(name, email, age, city) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, city);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Student Inserted Successfully!"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getStudents()
    {
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("----- STUDENT DETAILS -----");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                int age = rs.getInt("age");
                String city = rs.getString("city");

                System.out.println(
                        id + " | " + name + " | " +
                                email + " | " + age + " | " + city
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateStudent(int id, String name,
                              String email, int age,
                              String city) {

        String sql = "UPDATE students SET name=?, email=?, age=?, city=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, age);
            ps.setString(4, city);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
