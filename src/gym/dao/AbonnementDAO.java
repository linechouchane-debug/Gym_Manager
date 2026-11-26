   package gym.dao;

import gym.metier.Abonnement; // This will show an error until we create it in the next step!
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AbonnementDAO {

    // 1. Create the table (Notice the FOREIGN KEY linking it to the Adherent)
    public static void creerTable() {
        String sql = "CREATE TABLE IF NOT EXISTS abonnements ("
                   + "id_abo INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "type TEXT NOT NULL,"
                   + "date_debut TEXT,"
                   + "date_fin TEXT,"
                   + "id_adherent INTEGER,"
                   + "FOREIGN KEY(id_adherent) REFERENCES adherents(id)"
                   + ");";
                                                                                                                                 
        try (Connection conn = DataBaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Table 'abonnements' prête.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la création de la table : " + e.getMessage());
        }
    }

    // 2. Add a new subscription (CREATE)
    public static void ajouter(Abonnement abo) {
        String sql = "INSERT INTO abonnements(type, date_debut, date_fin, id_adherent) VALUES(?,?,?,?)";
        
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, abo.getType());
            pstmt.setString(2, abo.getDateDebut());
            pstmt.setString(3, abo.getDateFin());
            pstmt.setInt(4, abo.getIdAdherent()); // The ID of the client buying the membership
            
            pstmt.executeUpdate();
            System.out.println("Abonnement ajouté avec succès !");
            
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout de l'abonnement : " + e.getMessage());
        }
    }

    // 3. Get all subscriptions (READ)
    public static List<Abonnement> listerTous() {
        List<Abonnement> liste = new ArrayList<>();
        String sql = "SELECT * FROM abonnements";
        
        try (Connection conn = DataBaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Abonnement abo = new Abonnement();
                abo.setIdAbo(rs.getInt("id_abo"));
                abo.setType(rs.getString("type"));
                abo.setDateDebut(rs.getString("date_debut"));
                abo.setDateFin(rs.getString("date_fin"));
                abo.setIdAdherent(rs.getInt("id_adherent"));
                
                liste.add(abo);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la lecture des abonnements : " + e.getMessage());
        }
        return liste;
    }

    // 4. Delete a subscription (DELETE)
    public static void supprimer(int idAbo) {
        String sql = "delete from abonnements where id_abo = ?";
        
        try (Connection conn = DataBaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idAbo);
            pstmt.executeUpdate();
            System.out.println("Abonnement supprimé.");
            
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }
}