package gym.dao;

import gym.metier.Adherent; // Importe ta classe métier
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AdherentDAO {

    // 1. Créer la table si elle n'existe pas encore
    public static void creerTable() {
        String sql = "CREATE TABLE IF NOT EXISTS adherents ("
                   + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "nom TEXT NOT NULL,"
                   + "prenom TEXT NOT NULL,"
                   + "telephone TEXT"
                   + ");";
        
        try (Connection conn = DataBaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'adherents' prête.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la création de la table : " + e.getMessage());
        }
    }

    // 2. Ajouter un nouvel adhérent (CREATE)
    public static void ajouter(Adherent a) {
        String sql = "INSERT INTO adherents(nom, prenom, telephone) VALUES(?,?,?)";
        
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // On remplace les "?" par les vraies valeurs de l'objet
            pstmt.setString(1, a.getNom());
            pstmt.setString(2, a.getPrenom());
            pstmt.setString(3, a.getTelephone());
            
            pstmt.executeUpdate();
            System.out.println("Adhérent ajouté avec succès !");
            
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    // 3. Récupérer tous les adhérents pour les mettre dans le JTable (READ)
    public static List<Adherent> listerTous() {
        List<Adherent> liste = new ArrayList<>();
        String sql = "SELECT * FROM adherents";
        
        try (Connection conn = DataBaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            // On parcourt les résultats ligne par ligne
            while (rs.next()) {
                Adherent a = new Adherent();
                a.setId(rs.getInt("id"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));
                a.setTelephone(rs.getString("telephone"));
                
                liste.add(a); // On ajoute l'adhérent à la liste
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la lecture : " + e.getMessage());
        }
        return liste;
    }

    // 4. Supprimer un adhérent grâce à son ID (DELETE)
    public static void supprimer(int id) {
        String sql = "DELETE FROM adherents WHERE id = ?";
        
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Adhérent supprimé.");
            
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }
}