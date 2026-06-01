package dao;

import entities.Contact;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactDAO {

    public void add(Contact c) {
        try {
            Connection conn = SingletonConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO contact(nom, prenom, email, numtel, address) VALUES (?,?,?,?,?)");
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getNumtel());
            ps.setString(5, c.getAddress());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Contact> getAll() {
        List<Contact> list = new ArrayList<>();
        try {
            Connection conn = SingletonConnection.getInstance();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM contact");

            while(rs.next()) {
                list.add(new Contact(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("email"),
                        rs.getString("numtel"),
                        rs.getString("address")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void update(Contact c) {
        try {
            Connection conn = SingletonConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(
                    "UPDATE contact SET nom=?, prenom=?, email=?, numtel=?, address=? WHERE id=?");
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getNumtel());
            ps.setString(5, c.getAddress());
            ps.setInt(6, c.getId());
            ps.executeUpdate();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(Contact c) {
        try {
            Connection conn = SingletonConnection.getInstance();
            PreparedStatement ps = conn.prepareStatement(
                    "DELETE FROM contact WHERE id=?");
            ps.setInt(1, c.getId());
            ps.executeUpdate();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
