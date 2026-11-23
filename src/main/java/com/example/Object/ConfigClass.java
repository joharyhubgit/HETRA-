package com.example.Object;

public class ConfigClass {
    // private String id_classe;
    // private String id_type_batiment;
    private  Classe classe;
    private Type_batiment type_batiment;
    private Double surface_batie_min;
    private Double surface_batie_max;
    public Classe getClasse() {
        return classe;
    }

    public void setClasse(Classe classe) {
        this.classe = classe;
    }


   
    public Type_batiment getType_batiment() {
        return type_batiment;
    }

    public void setType_batiment(Type_batiment type_batiment) {
        this.type_batiment = type_batiment;
    }

    public Double getSurface_batie_min() {
        return surface_batie_min;
    }

    public void setSurface_batie_min(Double surface_batie_min) {
        this.surface_batie_min = surface_batie_min;
    }

    public Double getSurface_batie_max() {
        return surface_batie_max;
    }

    public void setSurface_batie_max(Double surface_batie_max) {
        this.surface_batie_max = surface_batie_max;
    }
}
