package org.example.gestionformetudiant.DAO;

import java.sql.SQLException;
import java.util.List;

public interface DAO<T, I> {
    T get(I id) throws SQLException;
    List<T> getAll() throws SQLException;
    void save(T t) throws SQLException;
    void update(T t) throws SQLException;
    void delete(T t) throws SQLException;
    String getNextId() throws SQLException;
}