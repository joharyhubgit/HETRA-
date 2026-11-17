package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import com.example.Object.Batiment;
import com.example.Utils.connection;

public class BatiementDAO {
    public Vector getAllBatiment(){
        Vector batiment = new Vector<>();
        try {
            Connection c = connection.getconnection();
            String sql = "select lot,longitude,latitude,surfacebatie,nombre_etage,type_construction,hetra,id_commune FROM batiment";
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Batiment b = new Batiment();
                b.setLot(rs.getString("lot"));
                b.setLatitude(rs.getDouble("latitude"));
                b.setLongitude(rs.getDouble("longitude"));
                b.setSurfaceBatie(rs.getInt("surfacebatie"));
                b.setNombreEtage(rs.getInt("nombre_etage"));
                b.setId_commune(rs.getInt("id_commune"));
                b.setHetra(rs.getInt("hetra"));
                b.setType_construction(rs.getString("type_construction"));
                batiment.add(b);
            }
            rs.close();
            ps.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return  batiment;
    }
        public void ajouterBatiment(Batiment b) {
        try {
            Connection c = connection.getconnection();
            String sql = "INSERT INTO batiment (lot, longitude, latitude, surfacebatie, nombre_etage, hetra, type_construction, id_commune) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, b.getLot());
            ps.setDouble(2, b.getLongitude());
            ps.setDouble(3, b.getLatitude());
            ps.setInt(4, b.getSurfaceBatie());
            ps.setInt(5, b.getNombreEtage());
            ps.setInt(6, b.getHetra());
            ps.setString(7, b.getType_construction());
            ps.setInt(8, b.getId_commune());
            ps.executeUpdate();
            ps.close();
            c.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
