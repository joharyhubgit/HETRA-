package com.example.Object;

public class Batiment {
    private String lot;
    private Double longitude;
    private Double latitude;
    private int surfaceBatie;
    private int nombreEtage;
    private String type_construction;
    private int hetra;

    public void setHetra(int hetra) {
        this.hetra = hetra;
    }

    public int getHetra() {
        int hetra = 0;
        if (surfaceBatie > 20 && surfaceBatie < 30) {
            hetra = 1000 * this.getSurfaceBatie();
            if (nombreEtage > 0) {
                int hetraetage = 0;
                for (int i = 0; i < nombreEtage; i++) {
                    if (type_construction.equals("hazo")) {
                        hetraetage += (int) (0.3 * 1000 * this.getSurfaceBatie());
                    } else if (type_construction.equals("biriky")) {
                        hetraetage += (int) (0.5 * 1000 * this.getSurfaceBatie());
                    } else if (type_construction.equals("parpin")) {
                        hetraetage += (int) (0.8 * 1000 * this.getSurfaceBatie());
                    }
                }
                hetra += hetraetage;
            }
        } else if (surfaceBatie > 30 && surfaceBatie < 45) {
            hetra = 1500 * this.getSurfaceBatie();
            if (nombreEtage > 0) {
                int hetraetage = 0;
                for (int i = 0; i < nombreEtage; i++) {
                    if (type_construction.equals("hazo")) {
                        hetraetage += (int) (0.3 * 1500 * this.getSurfaceBatie());
                    } else if (type_construction.equals("biriky")) {
                        hetraetage += (int) (0.5 * 1500 * this.getSurfaceBatie());
                    } else if (type_construction.equals("parpin")) {
                        hetraetage += (int) (0.8 * 1500 * this.getSurfaceBatie());
                    }
                }
                hetra += hetraetage;
            }
        } else if (surfaceBatie > 50 && surfaceBatie < 60) {
            hetra = 1800 * this.getSurfaceBatie();
            if (nombreEtage > 0) {
                int hetraetage = 0;
                for (int i = 0; i < nombreEtage; i++) {
                    if (type_construction.equals("hazo")) {
                        hetraetage += (int) (0.3 * 1800 * this.getSurfaceBatie());
                    } else if (type_construction.equals("biriky")) {
                        hetraetage += (int) (0.5 * 1800 * this.getSurfaceBatie());
                    } else if (type_construction.equals("parpin")) {
                        hetraetage += (int) (0.8 * 1800 * this.getSurfaceBatie());
                    }
                }
                hetra += hetraetage;
            }
        } else if (surfaceBatie > 60) {
            hetra = 2000 * this.getSurfaceBatie();
            if (nombreEtage > 0) {
                int hetraetage = 0;
                for (int i = 0; i < nombreEtage; i++) {
                    if (type_construction.equals("hazo")) {
                        hetraetage += (int) (0.3 * 2000 * this.getSurfaceBatie());
                    } else if (type_construction.equals("biriky")) {
                        hetraetage += (int) (0.5 * 2000 * this.getSurfaceBatie());
                    } else if (type_construction.equals("parpin")) {
                        hetraetage += (int) (0.8 * 2000 * this.getSurfaceBatie());
                    }
                }
                hetra += hetraetage;
            }
        }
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