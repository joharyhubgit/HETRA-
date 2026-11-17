package com.example.Object;

public class Commune {
    private int id_commune;
    private String nom_commune;

    public Commune() {
    }

    public Commune(int id_commune, String nom_commune) {
        this.id_commune = id_commune;
        this.nom_commune = nom_commune;
    }

    public int getId_commune() {
        return id_commune;
    }

    public void setId_commune(int id_commune) {
        this.id_commune = id_commune;
    }

    public String getNom_commune() {
        return nom_commune;
    }

    public void setNom_commune(String nom_commune) {
        this.nom_commune = nom_commune;
    }
}