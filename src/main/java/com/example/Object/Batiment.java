package com.example.Object;

public class Batiment {
    private String lot;
    private Double longitude;
    private Double latitude;
    private int surfaceBatie;
    private int nombreEtage;
    private String type_construction;
    private int hetra;
    private int id_commune;

    public int getId_commune() {
        return id_commune;
    }

    public void setId_commune(int id_commune) {
        this.id_commune = id_commune;
    }

    public void setHetra(int hetra) {
        this.hetra = hetra;
    }

    public int getHetra() {
        return hetra;
    }

    public String getLot() {
        return lot;
    }

    public void setLot(String lot) {
        this.lot = lot;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public int getSurfaceBatie() {
        return surfaceBatie;
    }

    public void setSurfaceBatie(int surfaceBatie) {
        this.surfaceBatie = surfaceBatie;
    }

    public int getNombreEtage() {
        return nombreEtage;
    }

    public void setNombreEtage(int nombreEtage) {
        this.nombreEtage = nombreEtage;
    }

    public String getType_construction() {
        return type_construction;
    }

    public void setType_construction(String type_construction) {
        this.type_construction = type_construction;
    }
}