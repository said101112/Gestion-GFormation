package org.example.gestionformetudiant.Utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/Gformation";
    private static final String USER = "postgres";
    private static final String PASSWORD = "said1234";
    public static Connection getConnection() {
          Connection con = null;
          try {
              con = DriverManager.getConnection(URL, USER, PASSWORD);
              System.out.println("Connection established");
          }catch(SQLException e){
              System.err.println("Erreur de connexion : " + e.getMessage());
          }
          return con;
    }
}
