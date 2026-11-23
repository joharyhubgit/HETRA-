package com.example.Utils;

import java.util.Vector;

import com.example.DAO.ConfigClassDAO;
import com.example.Object.Batiment;
import com.example.Object.ConfigClass;

public class CalculClasse {
    private Vector configs;

    public CalculClasse() {
        configs = new ConfigClassDAO().getAllConfigClass();
    }

    public String getClasse(Batiment b) {
        String resultat = "tsy classé";
        int surface = b.getSurfaceBatie();
        for (int i = 0; i < configs.size(); i++) {
            ConfigClass c = (ConfigClass) configs.get(i);

            String typeConfig = c.getType_batiment().getType_batiment();
            double min = c.getSurface_batie_min();
            Double max = c.getSurface_batie_max(); 

            if (typeConfig.equals(b.getType_construction())) {
                boolean pasDeLimite = (max == null);
                boolean dansLeMax = false;
                if (max != null) {
                    dansLeMax = (surface < max);
                }

                if (surface >= min && (pasDeLimite || dansLeMax)) {
                    resultat = c.getClasse().getNiveau();
                }
            }
        }
        return resultat;
    }
}
