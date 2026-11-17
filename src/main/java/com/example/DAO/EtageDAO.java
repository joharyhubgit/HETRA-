package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.example.Utils.connection;

public class EtageDAO {

    public void ajouterEtages(String lot, int[] surfaces) {
        try {
            Connection c = connection.getconnection();
            String sql = "INSERT INTO etage_batiment (lot, numero_etage, surface) VALUES (?, ?, ?)";
            PreparedStatement ps = c.prepareStatement(sql);
            for (int i = 0; i < surfaces.length; i++) {
                ps.setString(1, lot);
                ps.setInt(2, i + 1);
                ps.setInt(3, surfaces[i]);
                ps.executeUpdate();
            }
            ps.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}