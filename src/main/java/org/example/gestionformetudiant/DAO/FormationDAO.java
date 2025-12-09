package org.example.gestionformetudiant.DAO;
import org.example.gestionformetudiant.Model.Formation;
import org.example.gestionformetudiant.Utils.DBconnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FormationDAO implements FormationDAOInterface {
    @Override public List<Formation> getAll() throws SQLException {
        List<Formation> list = new ArrayList<>();
        try (Connection c = DBconnection.getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT * FROM Formation")) {
            while(rs.next()) list.add(new Formation(rs.getString("id"), rs.getString("name")));
        }
        return list;
    }
    @Override public void save(Formation f) throws SQLException {
        try (Connection c = DBconnection.getConnection(); PreparedStatement p = c.prepareStatement("INSERT INTO Formation VALUES (?, ?)")) {
            p.setString(1, f.getId()); p.setString(2, f.getName()); p.executeUpdate();
        }
    }
    @Override public String getNextId() throws SQLException {
        try (Connection c = DBconnection.getConnection(); ResultSet rs = c.createStatement().executeQuery("SELECT MAX(id) FROM Formation WHERE id LIKE 'F%'")) {
            if(rs.next() && rs.getString(1) != null) {
                int n = Integer.parseInt(rs.getString(1).substring(1));
                return String.format("F%03d", n + 1);
            }
        } catch(Exception e) { return "F001"; }
        return "F001";
    }
    // Implement other generic methods as empty
    @Override public Formation get(String id) { return null; }
    @Override public void update(Formation t) {}
    @Override public void delete(Formation t) {}
}