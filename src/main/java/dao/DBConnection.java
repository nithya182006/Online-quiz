package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    static Connection con;

    public static Connection getConnection() {   // ✅ Now it matches
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/quiz", "root", "");
                System.out.println("Connected");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}