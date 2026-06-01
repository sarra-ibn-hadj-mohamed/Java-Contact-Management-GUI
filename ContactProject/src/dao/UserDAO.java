package dao;

import java.sql.*;

public class UserDAO {

    public boolean login(String email, String password) {
        try {
            Connection conn = SingletonConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM user WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            return false;
        }
    }

    public void register(String email, String password) {
        try {
            Connection conn = SingletonConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO user(email,password) VALUES (?,?)");
            ps.setString(1, email);
            ps.setString(2, password);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
