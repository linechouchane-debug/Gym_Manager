package gym.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection {
    
    // L'adresse de ta base de données SQLite
    private static final String URL = "jdbc:sqlite:gym.db";

    // Méthode statique pour obtenir la connexion de n'importe où dans le projet
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Établissement de la connexion
            conn = DriverManager.getConnection(URL);
            System.out.println("Connexion à SQLite réussie !");
        } catch (SQLException e) {
            System.out.println("Erreur de connexion à la base de données : " + e.getMessage());
        }
        return conn;
    }
}