package com.example.Utils;
import javax.swing.SwingUtilities;

import com.example.UI.fenetre;
import com.example.UI.formulaire;
// classe ilaina amin'ny mba afahana mi execute anle JS ao amle javaFX
public class Pont {
    private formulaire from;
    public formulaire getFrom() {
        return from;
    }
    public void setFrom(formulaire from) {
        this.from = from;
    }
    private fenetre fenetre;
    public Pont(formulaire from, com.example.UI.fenetre fenetre) {
        this.from = from;
        this.fenetre = fenetre;
    }
    public fenetre getFenetre() {
        return fenetre;
    }
    public void setFenetre(fenetre fenetre) {
        this.fenetre = fenetre;
    }
    
        public void carteCliquee(double lat, double lng) {
            SwingUtilities.invokeLater(() -> {
                this.from.afficher(lat, lng);
                // miteny anle fenetre mba irecalculer anle mis en page
                this.fenetre.revalidate();
            });
        }
    }
