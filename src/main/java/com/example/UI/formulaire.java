package com.example.UI;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class formulaire extends JPanel {
    private final JTextField lot = new JTextField();
    private final JTextField etage = new JTextField();
    private final JTextField surfaceBatie = new JTextField();
    private final JComboBox<String> type_construction = new JComboBox<>(new String[] { "hazo", "biriky", "parpin" });
    private final JTextField latitude = new JTextField();
    private final JTextField longitude = new JTextField();
    private final JButton ajouter = new JButton("Enregistrer");
    private final JButton annuler = new JButton("Annuler");

    public formulaire() {
        setLayout(new GridLayout(2, 8, 5, 5));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));

        latitude.setEditable(false);
        longitude.setEditable(false);

        add(new JLabel("Lot"));
        add(new JLabel("Étages"));
        add(new JLabel("Surface bâtie"));
        add(new JLabel("Type"));
        add(new JLabel("Latitude"));
        add(new JLabel("Longitude"));
        add(new JLabel(""));
        add(new JLabel(""));

        add(lot);
        add(etage);
        add(surfaceBatie);
        add(type_construction);
        add(latitude);
        add(longitude);
        add(ajouter);
        add(annuler);

        setVisible(false);
    }

    public void afficher(double lat, double lng) {
        vider();
        latitude.setText(String.valueOf(lat));
        longitude.setText(String.valueOf(lng));
        setVisible(true);
    }

    public void vider() {
        lot.setText("");
        etage.setText("");
        surfaceBatie.setText("");
        type_construction.setSelectedIndex(0);
        latitude.setText("");
        longitude.setText("");
    }

    public JTextField getLot() { return lot; }
    public JTextField getEtage() { return etage; }
    public JTextField getSurfaceBatie() { return surfaceBatie; }
    public JComboBox<String> getType_construction() { return type_construction; }
    public JTextField getLatitude() { return latitude; }
    public JTextField getLongitude() { return longitude; }
    public JButton getAjouter() { return ajouter; }
    public JButton getAnnuler() { return annuler; }
}