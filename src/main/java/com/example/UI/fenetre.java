package com.example.UI;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.geom.Path2D;
import java.net.URL;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import com.example.UI.etageDialog;

import com.example.DAO.BatiementDAO;
import com.example.DAO.CommuneDAO;
import com.example.DAO.EtageDAO;
import com.example.DAO.QuartierDAO;
import com.example.DAO.TarifDAO;
import com.example.Object.Batiment;
import com.example.Object.Commune;
import com.example.Object.Quartier;
import com.example.Utils.CalculHetra;
import com.example.Utils.Pont;

import javafx.application.Platform;
import javafx.concurrent.Worker;
import javafx.embed.swing.JFXPanel;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import netscape.javascript.JSObject;

public class fenetre extends JFrame {
    private final formulaire form = new formulaire();

    private WebEngine moteur;
    CommuneDAO cd = new CommuneDAO();

    private void ajouterMarqueur(Batiment b1) {
        // mi afficher anle information rehetra
        String info = "<b>Lot :</b> " + b1.getLot()
                + "<br><b>Surface bâtie :</b> " + b1.getSurfaceBatie() + " m²"
                + "<br><b>Étages :</b> " + b1.getNombreEtage()
                + "<br><b>Type :</b> " + b1.getType_construction()
                + "<br><b>Commune :</b> " + cd.getNomCommune(b1.getId_commune())
                + "<br><b>Hetra :</b> " + b1.getHetra() + " Ar";
        // lasa entre apostrophe le texte sur java scripe donc \ lasa \\ de ' lasa \'
        info = info.replace("\\", "\\\\").replace("'", "\\'").replace("\n", " ");
        // micree anle marqueur si manisy anazy eo am carte ary atao sous forme
        // infobulle
        moteur.executeScript("L.marker([" + b1.getLatitude() + ", " + b1.getLongitude() + "])"
                + ".addTo(carte).bindTooltip('" + info + "');");

    }

    public static boolean isInPolygon(double latitute, double longitude, Vector points){
        // path2D classe mi representer chemin dessine en forme traits 
        Path2D.Double forme =  new Path2D.Double();
        for (int i = 0; i < points.size(); i++) {
            double[] point = ((double[])points.get(i));
            if(i == 0){
                // mi placer anle point iaingana
                forme.moveTo(point[0], point[1]);   
            }else{
                // mi dessiner anle point
                forme.lineTo(point[1], point[0]);
            }
        }
            // mirelier anle dernier sy le premier 
            forme.closePath();
            boolean isIn = false;
            isIn = forme.contains(longitude,latitute);
            // contains : fonction mi teste si les points ao anatinle forme true na false
        return  isIn;
    }

    public Quartier findQuartier(double latitude, double longitude, Vector quartier){
        for (int i = 0; i < quartier.size(); i++) {
            Quartier q = ((Quartier)quartier.get(i));
            if(isInPolygon(latitude, longitude, q.getPoints())){
                return  q;
            }
        }
        return  null;
    }

    private void ajouterQuartier(Quartier q) {
        if (q.getPoints().size() < 3) {
            return;
        }

        String points = "";
        for (int i = 0; i < q.getPoints().size(); i++) {
            double[] point = ((double[]) q.getPoints().get(i));
            if (i > 0) {
                points = points + ",";
            }
            points = points + "[" + point[0] + "," + point[1] + "]";
        }
        String nom = q.getNom().replace("\\", "\\\\").replace("'", "\\'");
        moteur.executeScript("L.polygon([" + points + "], {color: 'red', fillOpacity: 0.3})"
                + ".addTo(carte).bindTooltip('" + nom + "');");
    }

    private final Pont pont = new Pont(form, this);

    public fenetre() {

        // maka anle Carte.html
        setLayout(new java.awt.GridLayout(2, 8, 5, 5));
        URL adresse = fenetre.class.getResource("/Carte.html");

        // transformena sous forme chemin ilay carte
        String cheminAdresse = adresse.toExternalForm();
        setTitle("Hetra - Carte");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // composant qui contient le navigateur
        JFXPanel panneau = new JFXPanel();
        setLayout(new BorderLayout());
        add(panneau, BorderLayout.CENTER);
        add(form, BorderLayout.NORTH);
        JButton voirListe = new JButton("Voir liste");
        voirListe.addActionListener(e -> new Liste());
        add(voirListe, BorderLayout.SOUTH);
        setVisible(true);

        form.getAnnuler().addActionListener(new ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent arg0) {
                form.setVisible(false);
                form.vider();
                Platform.runLater(() -> moteur.executeScript("supprimerTemp();"));
            }
        });
        form.getAjouter().addActionListener(new ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent arg0) {
                String lot = form.getLot().getText();
                int etage = Integer.parseInt(form.getEtage().getText());
                int surfaceBatie = Integer.parseInt(form.getSurfaceBatie().getText());
                String type_construction = (String) form.getType_construction().getSelectedItem();
                double latitude = Double.parseDouble(form.getLatitude().getText());
                double longitude = Double.parseDouble(form.getLongitude().getText());

                String nomCommune = (String) form.getCommune().getSelectedItem();
                int idCommune = new CommuneDAO().getIdCommune(nomCommune);

                // Après "Enregistrer" : saisie de la surface bâtie de chaque étage
                int[] surfacesEtages = new int[0];
                if (etage > 0) {
                    surfacesEtages = new etageDialog(fenetre.this, etage).saisir();
                    if (surfacesEtages == null) {
                        return; // annulé : rien n'est enregistré
                    }
                }

                Batiment b = new Batiment();
                b.setLot(lot);
                b.setNombreEtage(etage);
                b.setSurfaceBatie(surfaceBatie);
                b.setType_construction(type_construction);
                b.setLatitude(latitude);
                b.setLongitude(longitude);
                b.setId_commune(idCommune);
                b.setHetra(new CalculHetra().calculer(type_construction, surfaceBatie, surfacesEtages));

                BatiementDAO dao = new BatiementDAO();
                dao.ajouterBatiment(b);
                new EtageDAO().ajouterEtages(lot, surfacesEtages);

                // ze mikitika web de tsy maintsy execute ao am le thread JAVAFx
                Platform.runLater(() -> {
                    // miantso anlay fonction ao JS manala anle marqueur
                    moteur.executeScript("supprimerTemp();"); // mamafa anle marqueur temporaire
                    ajouterMarqueur(b); // manisy anle marqueur définitif
                });

                form.setVisible(false);
                form.vider();
            }
        });
        // manao anle navigateut ao amle panneau
        Platform.runLater(() -> {
            // micree anle navigateur
            WebView vueWeb = new WebView();
            moteur = vueWeb.getEngine();
            // maka anle 'engine' pour charger le page zany oe carte.html le chemin misy
            // anle izy
            vueWeb.getEngine().load(cheminAdresse);
            // manohy anle chargement anle page web
            moteur.getLoadWorker().stateProperty().addListener((observable, ancien, nouveau) -> {
                // raha chargé le page
                if (nouveau == Worker.State.SUCCEEDED) {
                    // maka anle objet java scripe fa ataony sous forme java
                    JSObject window = (JSObject) moteur.executeScript("window");
                    // micree window.java mipointé any am pont
                    window.setMember("javaApp", pont);
                    // moteur.executeScript("L.marker(["+lat+" , " +lg+"]).addTo(carte);");
                    BatiementDAO b = new BatiementDAO();
                    Vector v = b.getAllBatiment();
                    for (int i = 0; i < v.size(); i++) {
                        ajouterMarqueur((Batiment) v.get(i));
                    }

                    Vector quartiers = new QuartierDAO().getAllPoygone();
                    for (int i = 0; i < quartiers.size(); i++) {
                        ajouterQuartier((Quartier) quartiers.get(i));
                    }
                }
            });
            // demarre la chargement de xarte.html
            moteur.load(cheminAdresse);
            // manao anle navigateur ao anaty Scene ao amle swing
            panneau.setScene(new Scene(vueWeb));
        });
    }

}
