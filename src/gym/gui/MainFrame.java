package gym.gui;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("GymManager - Logiciel de Gestion");
        setSize(850, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        // BUG CORRIGE : c'était "new MainFrame()" avant → boucle infinie !
        OngletAdherent panelAdherent = new OngletAdherent();
        OngletAbonnement panelAbonnement = new OngletAbonnement();

        tabbedPane.addTab("Adhérents", panelAdherent);
        tabbedPane.addTab("Abonnements", panelAbonnement);

        getContentPane().add(tabbedPane, BorderLayout.CENTER);
    }
}
