
package org.example.tp2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/studentsList")
public class TestJDBC extends HttpServlet {

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String url = "jdbc:postgresql://localhost:5432/isimm_lab2";
        String user = "postgres";
        String pwd = "0000";

        List<Student> students = new ArrayList<>();

        try (Connection connection = DriverManager.getConnection(url, user, pwd);
             Statement statement = connection.createStatement()
        ) {

            ResultSet rs = statement.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("section") + " | " +
                                rs.getDouble("grade")
                );
            }

            rs.close();

            String selectSQL = "SELECT * FROM students WHERE section = ?";

            try (PreparedStatement ps = connection.prepareStatement(selectSQL)) {

                ps.setString(1, "GL");

                try (ResultSet rs1 = ps.executeQuery()) {

                    while (rs1.next()) {
                        System.out.println(
                                rs1.getInt("id") + " | " +
                                        rs1.getString("name") + " | " +
                                        rs1.getString("section") + " | " +
                                        rs1.getDouble("grade")
                        );
                    }
                }
            }

            String insertSQL =
                    "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";

            try (PreparedStatement ps = connection.prepareStatement(insertSQL)) {

                ps.setString(1, "TestStudent");
                ps.setString(2, "GL");
                ps.setDouble(3, 18.0);

                int rows = ps.executeUpdate();
                System.out.println("Inserted rows: " + rows);
            }

            String updateSQL =
                    "UPDATE students SET grade = ? WHERE id = ?";

            try (PreparedStatement ps = connection.prepareStatement(updateSQL)) {

                ps.setDouble(1, 999.0);
                ps.setInt(2, 1);

                int rows = ps.executeUpdate();
                System.out.println("Updated rows: " + rows);
            }

            rs = statement.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("section") + " | " +
                                rs.getDouble("grade")
                );
            }

            rs.close();

            String deleteSQL = "DELETE FROM students WHERE id = ?";

            try (PreparedStatement ps = connection.prepareStatement(deleteSQL)) {

                ps.setInt(1, 2);

                int rows = ps.executeUpdate();
                System.out.println("Deleted rows: " + rows);
            }

            rs = statement.executeQuery("SELECT * FROM students");

            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("section"),
                        rs.getDouble("grade")
                ));
            }



            request.setAttribute("students", students);

            request.getRequestDispatcher("/students.jsp")
                    .forward(request, response);
            rs.close();
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
    }
}
