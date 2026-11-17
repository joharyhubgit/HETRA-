package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import com.example.Object.Tarif;
import com.example.Utils.connection;

public class TarifDAO {

    // Retourne tous les tarifs
    public Vector getAllTarif() {
        Vector tarifs = new Vector<>();
        try {
            Connection c = connection.getconnection();
            String sql = "SELECT type_construction, surface_min, surface_max, prix_m2 FROM tarif_batiment";
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Tarif t = new Tarif();
                t.setType_construction(rs.getString("type_construction"));
                t.setSurfaceMin(rs.getDouble("surface_min"));
                double max = rs.getDouble("surface_max");
                if (rs.wasNull()) {
                    max = 999999; // pas de limite (>40)
                }
                t.setSurfaceMax(max);
                t.setPrixM2(rs.getDouble("prix_m2"));
                tarifs.add(t);
            }
            rs.close();
            ps.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tarifs;
    }

    // Retourne le coefficient d'étage d'un type de construction
    public double getCoeffEtage(String type_construction) {
        double coeff = 0;
        try {
            Connection c = connection.getconnection();
            PreparedStatement ps = c.prepareStatement("SELECT coeff_etage FROM type_batiment WHERE type_construction = ?");
            ps.setString(1, type_construction);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                coeff = rs.getDouble("coeff_etage");
            }
            rs.close();
            ps.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return coeff;
    }
}