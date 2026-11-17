package com.example.Utils;

import java.util.Vector;

import com.example.DAO.TarifDAO;
import com.example.Object.Tarif;

public class CalculHetra {
    private TarifDAO dao = new TarifDAO();
    private Vector tarifs;

    public CalculHetra() {
        tarifs = dao.getAllTarif();
    }

    
    public double getPrixM2(String type, int surface) {
        double prix = 0;
        for (int i = 0; i < tarifs.size(); i++) {
            Tarif t = (Tarif) tarifs.get(i);
            if (t.getType_construction().equals(type) && surface > t.getSurfaceMin() && surface <= t.getSurfaceMax()) {
                prix = t.getPrixM2();
            }
        }
        return prix;
    }

    
    public int calculer(String type, int surfaceRdc, int[] surfacesEtages) {
        double coeff = dao.getCoeffEtage(type);
        double hetra = getPrixM2(type, surfaceRdc) * surfaceRdc;
        for (int i = 0; i < surfacesEtages.length; i++) {
            hetra = hetra + getPrixM2(type, surfacesEtages[i]) * surfacesEtages[i] * coeff;
        }
        return (int) Math.round(hetra);
    }
}