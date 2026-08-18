package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentService {
    private static final String URL = "jdbc:mysql://localhost:3306/student";
    private static final String USER = "root";
    private static final String PASSWORD = "Das@4069";
    private static Connection con = null;

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean register(int id, String name, String email, long redgno, String password) {
        String sql = "INSERT INTO student_data (id, name, email, redgno, password) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement prt = con.prepareStatement(sql)) {
            prt.setInt(1, id);
            prt.setString(2, name);
            prt.setString(3, email);
            prt.setLong(4, redgno);
            prt.setString(5, password);
            return prt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public String login(String email, String password) {
        String sql = "SELECT name FROM student_data WHERE email = ? AND password = ?";
        try (PreparedStatement prt = con.prepareStatement(sql)) {
            prt.setString(1, email);
            prt.setString(2, password);
            ResultSet rs = prt.executeQuery();
            if (rs.next()) {
                return rs.getString("name");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}