package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import com.example.Object.Commune;
import com.example.Utils.connection;

public class CommuneDAO {

    
    public String getNomCommune(int id_commune) {
        String nom = null;
        try {
            Connection c = connection.getconnection();
            PreparedStatement ps = c.prepareStatement("SELECT nom_commune FROM commune WHERE id = ?");
            ps.setInt(1, id_commune);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                nom = rs.getString("nom_commune");
            }
            rs.close();
            ps.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return nom;
    }


    public Vector getAllCommune() {
        Vector communes = new Vector<>();
        try {
            Connection c = connection.getconnection();
            PreparedStatement ps = c.prepareStatement("SELECT id, nom_commune FROM commune ORDER BY id");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Commune co = new Commune();
                co.setId_commune(rs.getInt("id"));
                co.setNom_commune(rs.getString("nom_commune"));
                communes.add(co);
            }
            rs.close();
            ps.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return communes;
    }

    
    public int getIdCommune(String nom_commune) {
        int id = -1;
        try {
            Connection c = connection.getconnection();
            PreparedStatement ps = c.prepareStatement("SELECT id FROM commune WHERE nom_commune = ?");
            ps.setString(1, nom_commune);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt("id");
            }
            rs.close();
            ps.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return id;
    }
}