package com.example.Object;

public class Tarif {
    private String type_construction;
    private double surfaceMin;
    private double surfaceMax;
    private double prixM2;

    public String getType_construction() {
        return type_construction;
    }

    public void setType_construction(String type_construction) {
        this.type_construction = type_construction;
    }

    public double getSurfaceMin() {
        return surfaceMin;
    }

    public void setSurfaceMin(double surfaceMin) {
        this.surfaceMin = surfaceMin;
    }

    public double getSurfaceMax() {
        return surfaceMax;
    }

    public void setSurfaceMax(double surfaceMax) {
        this.surfaceMax = surfaceMax;
    }

    public double getPrixM2() {
        return prixM2;
    }

    public void setPrixM2(double prixM2) {
        this.prixM2 = prixM2;
    }
}