package org.example.gestionformetudiant.DAO;
import org.example.gestionformetudiant.Model.Student;
import java.sql.SQLException;
import java.util.List;

public interface StudentDAOInterface extends DAO<Student, String> {
    List<Student> getStudentsByFormationId(String formationId) throws SQLException;
    float getFormationAverage(String formationId) throws SQLException;
}