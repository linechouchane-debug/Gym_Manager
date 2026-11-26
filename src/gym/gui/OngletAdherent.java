package gym.gui;

import gym.dao.AdherentDAO;
import gym.metier.Adherent;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class OngletAdherent extends JPanel {

    private JTextField txtNom;
    private JTextField txtPrenom;
    private JTextField txtTelephone;
    private DefaultTableModel tableModel;
    private JTable table;

    public OngletAdherent() {
        setLayout(new BorderLayout(10, 10));

        // ---- FORMULAIRE (à gauche) ----
        JPanel formPanel = new JPanel(new GridLayout(7, 1, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Nouvel Adhérent"));
        formPanel.setPreferredSize(new Dimension(250, 0));

        txtNom = new JTextField();
        txtPrenom = new JTextField();
        txtTelephone = new JTextField();

        formPanel.add(new JLabel("Nom :"));
        formPanel.add(txtNom);
        formPanel.add(new JLabel("Prénom :"));
        formPanel.add(txtPrenom);
        formPanel.add(new JLabel("Téléphone :"));
        formPanel.add(txtTelephone);

        JButton btnAjouter = new JButton("Ajouter");
        btnAjouter.setBackground(new Color(46, 204, 113));
        btnAjouter.setForeground(Color.WHITE);
        formPanel.add(btnAjouter);

        // ---- TABLE (à droite) ----
        tableModel = new DefaultTableModel(new String[]{"ID", "Nom", "Prénom", "Téléphone"}, 0);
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
            String nom = txtNom.getText().trim();
            String prenom = txtPrenom.getText().trim();
            String tel = txtTelephone.getText().trim();

            if (nom.isEmpty() || prenom.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Le nom et le prénom sont obligatoires.");
                return;
            }

            AdherentDAO.ajouter(new Adherent(nom, prenom, tel));
            txtNom.setText("");
            txtPrenom.setText("");
            txtTelephone.setText("");
            chargerTable(); // Rafraîchir la table
        });

        btnSupprimer.addActionListener((ActionEvent e) -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner une ligne.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            AdherentDAO.supprimer(id);
            chargerTable();
        });

        // Charger les données au démarrage
        chargerTable();
    }

    private void chargerTable() {
        tableModel.setRowCount(0); // Vider la table
        List<Adherent> liste = AdherentDAO.listerTous();
        for (Adherent a : liste) {
            tableModel.addRow(new Object[]{a.getId(), a.getNom(), a.getPrenom(), a.getTelephone()});
        }
    }
}
