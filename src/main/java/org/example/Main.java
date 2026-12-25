package org.example;

import org.example.config.DBConnection;
import org.example.java.StudentDAO;

import java.sql.Connection;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        StudentDAO dao = new StudentDAO();

        dao.addStudent(
                "Om",
                "om@gmail.com",
                30,
                "Pune"
        );

        dao.getStudents();
        dao.updateStudent(
                8,
                "Shweta M",
                "shwetam@gmail.com",
                23,
                "Mumbai"
        );
        dao.deleteStudent(12);
    }
}
