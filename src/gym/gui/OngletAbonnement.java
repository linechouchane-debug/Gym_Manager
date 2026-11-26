package gym.gui;

import gym.dao.AbonnementDAO;
import gym.metier.Abonnement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class OngletAbonnement extends JPanel {

    private JTextField txtType;
    private JTextField txtDateDebut;
    private JTextField txtDateFin;
    private JTextField txtIdAdherent;
    private DefaultTableModel tableModel;
    private JTable table;

    public OngletAbonnement() {
        setLayout(new BorderLayout(10, 10));

        // ---- FORMULAIRE (à gauche) ----
        JPanel formPanel = new JPanel(new GridLayout(9, 1, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nouvel Abonnement"));
        formPanel.setPreferredSize(new Dimension(270, 0));

        txtType = new JTextField();
        txtDateDebut = new JTextField();
        txtDateFin = new JTextField();
        txtIdAdherent = new JTextField();

        formPanel.add(new JLabel("Type (Mensuel, Annuel...) :"));
        formPanel.add(txtType);
        formPanel.add(new JLabel("Date début (JJ/MM/AAAA) :"));
        formPanel.add(txtDateDebut);
        formPanel.add(new JLabel("Date fin (JJ/MM/AAAA) :"));
        formPanel.add(txtDateFin);
        formPanel.add(new JLabel("ID du Client :"));
        formPanel.add(txtIdAdherent);

        JButton btnAjouter = new JButton("Ajouter Abonnement");
        btnAjouter.setBackground(new Color(46, 204, 113));
        btnAjouter.setForeground(Color.WHITE);
        formPanel.add(btnAjouter);

        // ---- TABLE (à droite) ----
        tableModel = new DefaultTableModel(new String[]{"ID Abo", "Type", "Date Début", "Date Fin", "ID Client"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // ---- BOUTON SUPPRIMER (en bas) ----
        JButton btnSupprimer = new JButton("Supprimer la sélection");
        btnSupprimer.setBackground(new Color(231, 76, 60));
        btnSupprimer.setForeground(Color.WHITE);

        add(formPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
        add(btnSupprimer, BorderLayout.SOUTH);

        // ---- ACTIONS ----
        btnAjouter.addActionListener((ActionEvent e) -> {
            String type = txtType.getText().trim();
            String debut = txtDateDebut.getText().trim();
            String fin = txtDateFin.getText().trim();
            String idStr = txtIdAdherent.getText().trim();

            if (type.isEmpty() || idStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Le type et l'ID client sont obligatoires.");
                return;
            }

            try {
                int idAdherent = Integer.parseInt(idStr);
                AbonnementDAO.ajouter(new Abonnement(type, debut, fin, idAdherent));
                txtType.setText("");
                txtDateDebut.setText("");
                txtDateFin.setText("");
                txtIdAdherent.setText("");
                chargerTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "L'ID client doit être un nombre entier.");
            }
        });

        btnSupprimer.addActionListener((ActionEvent e) -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une ligne.");
                return;
            }
            int idAbo = (int) tableModel.getValueAt(row, 0);
            AbonnementDAO.supprimer(idAbo);
            chargerTable();
        });

        // Charger les vraies données depuis la DB au démarrage
        chargerTable();
    }

    private void chargerTable() {
        tableModel.setRowCount(0); // Vider la table
        List<Abonnement> liste = AbonnementDAO.listerTous();
        for (Abonnement a : liste) {
            tableModel.addRow(new Object[]{a.getIdAbo(), a.getType(), a.getDateDebut(), a.getDateFin(), a.getIdAdherent()});
        }
    }
}
