package org.example;

import java.sql.*;
import java.util.Scanner;

public class JdbcConnection {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "nitishSQL";

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String userPassword = sc.nextLine();

        sc.close();

        String insertQuery = "INSERT INTO users (username, email, password) VALUES (?, ?, ?)";
        String selectQuery = "SELECT * FROM users";

        try (
                Connection conn = DriverManager.getConnection(url, user, password);
                PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
                Statement selectStmt = conn.createStatement();
        ) {
            // Set values for insert
            insertStmt.setString(1, username);
            insertStmt.setString(2, email);
            insertStmt.setString(3, userPassword);

            int rowsInserted = insertStmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("✔ Data inserted successfully!");
            }

            // Fetch and display all records
            ResultSet rs = selectStmt.executeQuery(selectQuery);
            System.out.println("📋 Users Table:");
            while (rs.next()) {
                System.out.println(
                        "Username: " + rs.getString("username") +
                                ", Email: " + rs.getString("email") +
                                ", Password: " + rs.getString("password")
                );
            }
            rs.close(); // Important to close ResultSet
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        } finally {
            System.out.println("✅ Always run finally block");
        }
    }
}
