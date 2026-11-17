package com.example.UI;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class etageDialog extends JDialog {
    private JTextField[] champs;
    private int[] resultat = null;

    public etageDialog(JFrame parent, int nombreEtage) {
        super(parent, "Surface bâtie par étage", true);
        champs = new JTextField[nombreEtage];

        JPanel saisie = new JPanel(new GridLayout(nombreEtage, 2, 5, 5));
        saisie.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        for (int i = 0; i < nombreEtage; i++) {
            champs[i] = new JTextField(10);
            saisie.add(new JLabel("Étage " + (i + 1) + " - surface (m²)"));
            saisie.add(champs[i]);
        }

        JButton valider = new JButton("Valider");
        JButton annuler = new JButton("Annuler");
        valider.addActionListener(e -> valider());
        annuler.addActionListener(e -> dispose());

        JPanel boutons = new JPanel();
        boutons.add(valider);
        boutons.add(annuler);

        setLayout(new BorderLayout());
        add(saisie, BorderLayout.CENTER);
        add(boutons, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(parent);
    }

    private void valider() {
        int[] valeurs = new int[champs.length];
        try {
            for (int i = 0; i < champs.length; i++) {
                valeurs[i] = Integer.parseInt(champs[i].getText().trim());
                if (valeurs[i] <= 0) {
                    throw new NumberFormatException();
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Entre une surface valide (entier > 0) pour chaque étage.");
            return;
        }
        resultat = valeurs;
        dispose();
    }

    public int[] saisir() {
        setVisible(true);
        return resultat;
    }
}