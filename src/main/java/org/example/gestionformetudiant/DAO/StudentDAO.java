package org.example.gestionformetudiant.DAO;

import org.example.gestionformetudiant.Model.Student;
import org.example.gestionformetudiant.Utils.DBconnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO implements StudentDAOInterface {
    @Override
    public void save(Student obj) throws SQLException {
        String sql = "INSERT INTO Student (id, name, moyenne, formation_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBconnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, obj.getId());
            pstmt.setString(2, obj.getName());
            pstmt.setFloat(3, obj.getMoyenne());
            pstmt.setString(4, obj.getFormationId());
            pstmt.executeUpdate();
        }
    }
    @Override
    public List<Student> getStudentsByFormationId(String fid) throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Student WHERE formation_id = ?";
        try (Connection conn = DBconnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, fid);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) list.add(new Student(rs.getString("id"), rs.getString("name"), rs.getFloat("moyenne"), rs.getString("formation_id")));
            }
        }
        return list;
    }
    @Override
    public float getFormationAverage(String fid) throws SQLException {
        String sql = "SELECT AVG(moyenne) FROM Student WHERE formation_id = ?";
        try (Connection conn = DBconnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, fid);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getFloat(1);
            }
        }
        return 0;
    }
    @Override
    public String getNextId() throws SQLException {
        String sql = "SELECT MAX(id) AS last_id FROM Student WHERE id LIKE 'E%'";
        try (Connection conn = DBconnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next() && rs.getString("last_id") != null) {
                try {
                    int num = Integer.parseInt(rs.getString("last_id").substring(1));
                    return String.format("E%03d", num + 1);
                } catch (Exception e) { return "E999"; }
            }
        }
        return "E001";
    }
    // Méthodes non utilisées
    @Override public Student get(String id) { return null; }
    @Override public List<Student> getAll() { return new ArrayList<>(); }
    @Override public void update(Student obj) {}
    @Override public void delete(Student obj) {}
}