package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
 import java.lang.*;
import java.util.Scanner;

public class JdbcConnection {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb"; // Corrected typo in "mysql"
        String user = "root";
        String password = "nitishSQL";
        Scanner sc=new Scanner(System.in);
        String Qr=sc.nextLine();
        sc.close();
        try (
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(Qr);
        ) {
            while (rs.next()) {
                System.out.println(rs.getString("email")); // Fixed wrong syntax
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
        finally{
             System.out.println("Always run finall blcok");
        }
    }
}
