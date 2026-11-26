package gym.main;

import gym.dao.AbonnementDAO;
import gym.dao.AdherentDAO;
import gym.gui.MainFrame;

public class Main {

    public static void main(String[] args) {
        // 1. Initialisation de la base de données (Création des tables si elles n'existent pas)
        System.out.println("Vérification de la base de données...");
        AdherentDAO.creerTable();
        AbonnementDAO.creerTable();
        
        // 2. Lancement de l'interface graphique
        System.out.println("Lancement de l'interface graphique...");
        
        // Utilisation d'un thread séparé pour Swing (Bonne pratique Java)
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MainFrame frame = new MainFrame();
                    frame.setVisible(true); // Rend la fenêtre visible
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}