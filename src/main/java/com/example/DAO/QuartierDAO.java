package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import com.example.Object.Quartier;
import com.example.Utils.connection;

public class QuartierDAO {
    public  Vector getAllPoygone(){
        Vector polygones = new Vector<>();
        try {
            Connection con = connection.getconnection();
            String sql = "SELECT nom, latitude, longitude FROM quartier ORDER BY nom, points";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            Quartier q = null;
            while (rs.next()) {
                String nom = rs.getString("nom");
                if(q == null ||!q.getNom().equals(nom)){
                    q = new Quartier();
                    q.setNom(nom);
                    polygones.add(q);
                }
                q.setPoints(rs.getDouble("latitude"), rs.getDouble("longitude"));
            }
            rs.close();
            ps.close();
            con.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        return  polygones;
    }
}
