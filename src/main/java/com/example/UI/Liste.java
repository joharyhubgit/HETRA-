package com.example.UI;

import java.awt.BorderLayout;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import com.example.DAO.BatiementDAO;
import com.example.DAO.CommuneDAO;
import com.example.Object.Batiment;
import com.example.Utils.CalculClasse;

public class Liste extends JFrame {

    public Liste() {
        setTitle("Liste des bâtiments");
        setSize(800, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] colonnes = { "Lot", "Commune", "Surface bâtie (m²)", "Étages", "Type", "Hetra (Ar)","classe" };
        DefaultTableModel modele = new DefaultTableModel(colonnes, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        CommuneDAO cd = new CommuneDAO();
        Vector batiments = new BatiementDAO().getAllBatiment();
        long totalHetra = 0;

        for (int i = 0; i < batiments.size(); i++) {
            Batiment b = (Batiment) batiments.get(i);
            int hetra = b.getHetra();
            totalHetra += hetra;
            CalculClasse calc = new  CalculClasse();
            String classe = calc.getClasse(b);
            modele.addRow(new Object[] {
                    b.getLot(),
                    cd.getNomCommune(b.getId_commune()),
                    b.getSurfaceBatie(),
                    b.getNombreEtage(),
                    b.getType_construction(),
                    hetra,
                    classe
            });
        }

        JTable table = new JTable(modele);
        table.setAutoCreateRowSorter(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JLabel total = new JLabel("Total Hetra : " + totalHetra + " Ar", SwingConstants.RIGHT);
        total.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 12));
        total.setFont(total.getFont().deriveFont(java.awt.Font.BOLD, 14f));
        add(total, BorderLayout.SOUTH);

        setVisible(true);
    }
}