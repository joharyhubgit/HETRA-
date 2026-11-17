package com.example.Object;

import java.util.Vector;

public class Quartier {
    private String nom;
    private Vector points = new Vector<>();
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public Vector getPoints() {
        return points;
    }
    public void setPoints(double latitude, double longitude) {
        points.add(new double[]{latitude,longitude});
    }

    
    
}