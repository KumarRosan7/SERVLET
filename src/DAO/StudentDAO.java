package DAO;

import entity.Student;
import main.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class StudentDAO {

    public boolean saveStudent(Student student) {

        String sql = "INSERT INTO student_data (id, name, domain) VALUES (?, ?, ?)";
        try {
            Connection connection = DBConnection.getConnection();
            if (connection == null) {
                return false;
            }
            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, student.getId());
            statement.setString(2, student.getName());
            statement.setString(3, student.getDomain());

            int rows = statement.executeUpdate();

            statement.close();
            connection.close();

            return rows > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}