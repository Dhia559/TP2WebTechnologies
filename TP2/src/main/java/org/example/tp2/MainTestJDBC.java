
package org.example.tp2;

import java.sql.*;

public class MainTestJDBC {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/isimm_lab2";
        String user = "postgres";
        String pwd = "0000";

        try (
                Connection connection = DriverManager.getConnection(url, user, pwd);
                Statement statement = connection.createStatement()
        ) {

            System.out.println("Connection successfully established!");

            // 1. SELECT ALL STUDENTS
            String query = "SELECT * FROM students";

            ResultSet rs = statement.executeQuery(query);

            System.out.println("\nALL STUDENTS:");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("section") + " | " +
                                rs.getDouble("grade")
                );
            }

            rs.close();

            // 2. SELECT STUDENTS FROM GL
            String selectSQL = "SELECT * FROM students WHERE section = ?";

            try (PreparedStatement ps = connection.prepareStatement(selectSQL)) {

                ps.setString(1, "GL");

                try (ResultSet rs1 = ps.executeQuery()) {

                    System.out.println("\nGL STUDENTS:");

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

                System.out.println("\nInserted rows: " + rows);
            }

            // 4. UPDATE STUDENT WITH ID = 2
            String updateSQL =
                    "UPDATE students SET grade = ? WHERE id = ?";

            try (PreparedStatement ps = connection.prepareStatement(updateSQL)) {

                ps.setDouble(1, 999.0);
                ps.setInt(2, 2);

                int rows = ps.executeUpdate();

                System.out.println("Updated rows: " + rows);
            }

            // 5. DISPLAY TABLE AFTER UPDATE
            System.out.println("\nSTUDENTS AFTER UPDATE:");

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


            String deleteSQL =
                    "DELETE FROM students WHERE id = ?";

            try (PreparedStatement ps = connection.prepareStatement(deleteSQL)) {

                ps.setInt(1, 2);

                int rows = ps.executeUpdate();

                System.out.println("\nDeleted rows: " + rows);
            }

            System.out.println("\nFINAL STUDENTS TABLE:");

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

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
